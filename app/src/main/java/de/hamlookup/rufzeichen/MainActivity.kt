package de.hamlookup.rufzeichen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import de.hamlookup.rufzeichen.ui.AppViewModelFactory
import de.hamlookup.rufzeichen.ui.navigation.MainScreen
import de.hamlookup.rufzeichen.ui.theme.RufzeichenTheme
import de.hamlookup.rufzeichen.ui.tools.ToolPage

class MainActivity : ComponentActivity() {

    companion object {
        /** Intent extra: name of a [ToolPage] to open directly (used by the widget). */
        const val EXTRA_OPEN_TOOL = "de.hamlookup.rufzeichen.OPEN_TOOL"
    }

    private val toolRequest = mutableStateOf<Pair<ToolPage, Int>?>(null)
    private var requestCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (savedInstanceState == null) handleIntent(intent)

        val app = application as RufzeichenApplication
        val factory = AppViewModelFactory(
            callsignRepository = app.callsignRepository,
            settingsRepository = app.settingsRepository
        )

        setContent {
            RufzeichenTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MainScreen(factory = factory, toolRequest = toolRequest.value)
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val name = intent?.getStringExtra(EXTRA_OPEN_TOOL) ?: return
        val page = runCatching { ToolPage.valueOf(name) }.getOrNull() ?: return
        toolRequest.value = page to ++requestCounter
    }
}
