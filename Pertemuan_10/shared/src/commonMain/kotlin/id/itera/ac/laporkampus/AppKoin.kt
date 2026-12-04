
package id.itera.ac.laporkampus

import androidx.compose.runtime.Composable
import id.itera.ac.laporkampus.ai.AsistenLaporan
import id.itera.ac.laporkampus.ai.AsistenPalsu
import id.itera.ac.laporkampus.db.LaporKampusDb
import id.itera.ac.laporkampus.di.dataModule
import id.itera.ac.laporkampus.di.uiModule
import org.koin.compose.KoinApplication

@Composable
fun AppKoin(
    db: LaporKampusDb,
    asisten: AsistenLaporan = AsistenPalsu()
) {
    KoinApplication(
        application = {
            modules(dataModule, uiModule)
        }
    ) {
        App(db, asisten)
    }
}
