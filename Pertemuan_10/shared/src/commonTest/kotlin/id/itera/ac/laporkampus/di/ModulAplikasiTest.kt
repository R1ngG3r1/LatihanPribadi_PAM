package id.itera.ac.laporkampus.di

import id.itera.ac.laporkampus.ai.AsistenLaporan
import id.itera.ac.laporkampus.ai.AsistenPalsu
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin

class ModulAplikasiTest {

    @Test
    fun koinMenyediakanAsistenLaporan() {
        try {
            val koin = startKoin {
                modules(dataModule, uiModule)
            }.koin

            val asisten = koin.get<AsistenLaporan>()

            assertTrue(asisten is AsistenPalsu)
        } finally {
            stopKoin()
        }
    }
}