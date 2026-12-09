package de.hamlookup.rufzeichen.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class DxSpot(
    val dxcall: String,
    val freqKhz: Double,
    val band: String?,
    val mode: String?,
    val spotter: String?,
    val comment: String?,
    /** ISO time in UTC, e.g. 2026-12-09T08:09:00Z */
    val timeUtc: String,
    val country: String?,
    val continent: String?,
    val lotw: Boolean
)

data class DxClusterResult(
    val spots: List<DxSpot>,
    val fetchedAt: String?,
    val stale: Boolean,
    val windowMinutes: Int,
    val sourceName: String,
    val sourceUrl: String
)

/**
 * DX cluster spots via our own backend (`/dxcluster`), which polls HamQTH once
 * a minute and filters for us. Only the chosen filters (band/mode/continent)
 * are sent – no user data.
 */
class DxClusterDataSource(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()
) {
    suspend fun load(
        baseUrl: String,
        band: String?,
        mode: String?,
        continent: String?,
        limit: Int = 150
    ): kotlin.Result<DxClusterResult> = withContext(Dispatchers.IO) {
        runCatching {
            val url = "${baseUrl.trimEnd('/')}/dxcluster".toHttpUrlOrNull()!!.newBuilder().apply {
                band?.let { addQueryParameter("band", it) }
                mode?.let { addQueryParameter("mode", it) }
                continent?.let { addQueryParameter("cont", it) }
                addQueryParameter("limit", limit.toString())
            }.build()
            val req = Request.Builder().url(url).header("User-Agent", "RufzeichenApp-Android").build()
            client.newCall(req).execute().use { resp ->
                val body = resp.body?.string()
                require(!body.isNullOrBlank()) { "empty response" }
                val json = JSONObject(body)
                require(json.optString("status") == "ok") { json.optString("message", "unavailable") }
                parse(json)
            }
        }
    }

    companion object {
        private fun JSONObject.str(k: String): String? =
            if (!has(k) || isNull(k)) null else optString(k).ifBlank { null }

        fun parse(json: JSONObject): DxClusterResult {
            val arr = json.optJSONArray("spots")
            val spots = ArrayList<DxSpot>()
            if (arr != null) for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val call = o.str("dxcall") ?: continue
                val time = o.str("time") ?: continue
                val f = o.optDouble("freq_khz")
                if (f.isNaN()) continue
                spots += DxSpot(
                    dxcall = call, freqKhz = f, band = o.str("band"), mode = o.str("mode"),
                    spotter = o.str("spotter"), comment = o.str("comment"), timeUtc = time,
                    country = o.str("country"), continent = o.str("continent"),
                    lotw = o.optBoolean("lotw", false)
                )
            }
            val src = json.optJSONObject("source")
            return DxClusterResult(
                spots = spots,
                fetchedAt = json.str("fetched_at"),
                stale = json.optBoolean("stale", false),
                windowMinutes = json.optInt("window_minutes", 30),
                sourceName = src?.str("name") ?: "HamQTH.com",
                sourceUrl = src?.str("url") ?: "https://www.hamqth.com/dxcluster.php"
            )
        }
    }
}
