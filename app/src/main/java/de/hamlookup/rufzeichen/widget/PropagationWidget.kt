package de.hamlookup.rufzeichen.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.RemoteViews
import de.hamlookup.rufzeichen.MainActivity
import de.hamlookup.rufzeichen.R
import de.hamlookup.rufzeichen.RufzeichenApplication
import de.hamlookup.rufzeichen.data.remote.Propagation
import de.hamlookup.rufzeichen.data.remote.PropagationDataSource
import de.hamlookup.rufzeichen.data.repository.DEFAULT_BACKEND_URL
import de.hamlookup.rufzeichen.ui.Loc
import de.hamlookup.rufzeichen.ui.tools.ToolPage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * Home screen widget "Funkwetter": SFI, K and A index plus the HF band
 * conditions (day/night). Updates every 30 min (system minimum) from our own
 * backend; the last good answer is cached so the widget never goes blank.
 * Tapping opens the app on the propagation screen.
 */
class PropagationWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        // Show the cached state right away, then refresh in the background.
        render(context, manager, ids, cached(context), stale = false, failed = false)
        val pending = goAsync()
        scope.launch {
            try {
                refresh(context.applicationContext)
            } finally {
                pending.finish()
            }
        }
    }

    companion object {
        private const val PREFS = "propagation_widget"
        private const val KEY_JSON = "json"
        private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        private val client by lazy {
            OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(15, TimeUnit.SECONDS)
                .build()
        }

        private const val GOOD = 0xFF66BB6A.toInt()
        private const val FAIR = 0xFFFFCA28.toInt()
        private const val POOR = 0xFFEF5350.toInt()
        private const val NEUTRAL = 0xB3FFFFFF.toInt()

        private suspend fun refresh(context: Context) {
            val mgr = AppWidgetManager.getInstance(context)
            val ids = mgr.getAppWidgetIds(ComponentName(context, PropagationWidget::class.java))
            if (ids.isEmpty()) return
            val baseUrl = runCatching {
                (context as? RufzeichenApplication)?.settingsRepository?.settings?.first()?.backendUrl
            }.getOrNull()?.ifBlank { null } ?: DEFAULT_BACKEND_URL
            val fresh = withTimeoutOrNull(25_000L) { fetch(baseUrl) }
            if (fresh != null) {
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                    .putString(KEY_JSON, fresh.second).apply()
                render(context, mgr, ids, fresh.first, stale = fresh.first.stale, failed = false)
            } else {
                render(context, mgr, ids, cached(context), stale = true, failed = true)
            }
        }

        private fun fetch(baseUrl: String): Pair<Propagation, String>? = try {
            val req = Request.Builder().url("${baseUrl.trimEnd('/')}/propagation")
                .header("User-Agent", "RufzeichenApp-Android-Widget").build()
            client.newCall(req).execute().use { resp ->
                val body = resp.body?.string()
                val json = body?.let { JSONObject(it) }
                if (json == null || json.optString("status") != "ok") null
                else PropagationDataSource.parse(json) to (body ?: "")
            }
        } catch (_: Exception) {
            null
        }

        private fun cached(context: Context): Propagation? = try {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_JSON, null)
                ?.let { PropagationDataSource.parse(JSONObject(it)) }
        } catch (_: Exception) {
            null
        }

        private fun condColor(v: String?): Int = when (v?.trim()?.lowercase()) {
            "good" -> GOOD
            "fair" -> FAIR
            "poor", "band closed" -> POOR
            else -> NEUTRAL
        }

        private fun num(v: Double?): String = v?.let { "%.0f".format(Locale.US, it) } ?: "–"

        private fun render(
            context: Context,
            mgr: AppWidgetManager,
            ids: IntArray,
            p: Propagation?,
            stale: Boolean,
            failed: Boolean
        ) {
            val v = RemoteViews(context.packageName, R.layout.widget_propagation)
            v.setTextViewText(R.id.title, Loc.toolWx)
            v.setTextViewText(R.id.m1_label, "SFI")
            v.setTextViewText(R.id.m2_label, Loc.wxK)
            v.setTextViewText(R.id.m3_label, Loc.wxA)
            v.setTextViewText(R.id.hdr_band, Loc.wxBand)
            v.setTextViewText(R.id.hdr_day, Loc.wxDay)
            v.setTextViewText(R.id.hdr_night, Loc.wxNight)

            val nameIds = intArrayOf(R.id.b1_name, R.id.b2_name, R.id.b3_name, R.id.b4_name)
            val dayIds = intArrayOf(R.id.b1_day, R.id.b2_day, R.id.b3_day, R.id.b4_day)
            val nightIds = intArrayOf(R.id.b1_night, R.id.b2_night, R.id.b3_night, R.id.b4_night)

            if (p != null) {
                val s = p.solar
                v.setTextViewText(R.id.m1_value, num(s.sfi))
                v.setTextViewText(R.id.m2_value, num(s.kIndex))
                v.setTextColor(R.id.m2_value, s.kIndex?.let { if (it >= 5) POOR else if (it >= 4) FAIR else GOOD } ?: NEUTRAL)
                v.setTextViewText(R.id.m3_value, num(s.aIndex))
                v.setTextColor(R.id.m3_value, s.aIndex?.let { if (it >= 30) POOR else if (it >= 16) FAIR else GOOD } ?: NEUTRAL)
                v.setTextViewText(R.id.updated, p.updated?.let { shortUpdated(it) } ?: "")
                for (i in 0 until 4) {
                    val b = p.bands.getOrNull(i)
                    v.setTextViewText(nameIds[i], b?.name?.replace("-", "–") ?: "")
                    v.setTextViewText(dayIds[i], b?.let { Loc.wxCondition(it.day) } ?: "")
                    v.setTextColor(dayIds[i], condColor(b?.day))
                    v.setTextViewText(nightIds[i], b?.let { Loc.wxCondition(it.night) } ?: "")
                    v.setTextColor(nightIds[i], condColor(b?.night))
                }
            } else {
                v.setTextViewText(R.id.updated, "")
            }

            val status = when {
                p == null && failed -> Loc.wxWidgetError
                p == null -> Loc.wxLoading
                stale -> Loc.wxWidgetStale
                else -> null
            }
            v.setViewVisibility(R.id.status, if (status != null) View.VISIBLE else View.GONE)
            v.setTextViewText(R.id.status, status ?: "")

            val intent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
                putExtra(MainActivity.EXTRA_OPEN_TOOL, ToolPage.WX.name)
            }
            val pi = PendingIntent.getActivity(
                context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            v.setOnClickPendingIntent(R.id.widget_root, pi)
            ids.forEach { mgr.updateAppWidget(it, v) }
        }

        /** "15 Nov 2026 2128 GMT" -> "21:28 UTC" */
        private fun shortUpdated(s: String): String =
            Regex("""(\d{2})(\d{2})\s*GMT""").find(s)?.let { "${it.groupValues[1]}:${it.groupValues[2]} UTC" } ?: s
    }
}
