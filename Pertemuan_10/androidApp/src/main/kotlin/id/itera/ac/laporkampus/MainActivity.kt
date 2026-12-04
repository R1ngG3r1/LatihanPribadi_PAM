
package id.itera.ac.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.itera.ac.laporkampus.ai.AsistenGemini
import id.itera.ac.laporkampus.data.DriverFactory
import id.itera.ac.laporkampus.data.buatClient
import id.itera.ac.laporkampus.db.LaporKampusDb

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val db = LaporKampusDb(DriverFactory(this).createDriver())
        isiContoh(db)

        val asisten = AsistenGemini(
            client = buatClient(),
            kunci = BuildConfig.GEMINI_API_KEY,
            urlGemini = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent"
        )

        setContent {
            AppKoin(db, asisten)
        }
    }
}
