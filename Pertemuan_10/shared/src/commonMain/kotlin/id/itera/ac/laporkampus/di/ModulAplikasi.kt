
package id.itera.ac.laporkampus.di

import id.itera.ac.laporkampus.ai.AsistenLaporan
import id.itera.ac.laporkampus.ai.AsistenPalsu
import id.itera.ac.laporkampus.data.LaporanApi
import id.itera.ac.laporkampus.data.Sumber
import id.itera.ac.laporkampus.data.SumberLaporanJaringan
import id.itera.ac.laporkampus.data.buatClient
import id.itera.ac.laporkampus.model.Laporan
import id.itera.ac.laporkampus.ui.AsistenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan(get()) }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { AsistenViewModel(get()) }
}
