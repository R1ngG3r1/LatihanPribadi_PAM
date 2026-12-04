
package id.itera.ac.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.itera.ac.laporkampus.data.DriverFactory
import id.itera.ac.laporkampus.db.LaporKampusDb

fun main() = application {
    val db = LaporKampusDb(DriverFactory().createDriver())
    isiContoh(db)

    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus",
    ) {
        AppKoin(db)
    }
}
