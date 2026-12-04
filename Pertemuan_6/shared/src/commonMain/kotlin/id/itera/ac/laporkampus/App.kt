
package id.itera.ac.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.itera.ac.laporkampus.data.LaporanApi
import id.itera.ac.laporkampus.data.SumberLaporanJaringan
import id.itera.ac.laporkampus.data.buatClient
import id.itera.ac.laporkampus.model.Laporan
import id.itera.ac.laporkampus.model.StatusLaporan
import id.itera.ac.laporkampus.nav.RuteAsisten
import id.itera.ac.laporkampus.nav.RuteBeranda
import id.itera.ac.laporkampus.nav.RuteDetail
import id.itera.ac.laporkampus.nav.RuteForm
import id.itera.ac.laporkampus.nav.RuteProfil
import id.itera.ac.laporkampus.nav.TAB
import id.itera.ac.laporkampus.nav.pindahTab
import id.itera.ac.laporkampus.ui.DaftarScreen
import id.itera.ac.laporkampus.ui.DaftarViewModel
import id.itera.ac.laporkampus.ui.DetailViewModel
import id.itera.ac.laporkampus.ui.FormLaporanScreen
import id.itera.ac.laporkampus.ui.LayarAsisten
import id.itera.ac.laporkampus.ui.LayarDetail
import id.itera.ac.laporkampus.ui.LayarProfil

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null,
        StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null,
        StatusLaporan.Selesai("Keran diganti"))
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

val sumber = SumberLaporanJaringan(LaporanApi(buatClient()))

@Composable
fun App() = MaterialTheme {
    LaporKampusApp()
}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination
                        ?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, RuteBeranda, Modifier.padding(padding)) {
            composable<RuteBeranda> {
                DaftarScreen(
                    vm = viewModel { DaftarViewModel(sumber) },
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber) }
                val laporan by vm.laporan.collectAsState()
                LayarDetail(laporan, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    sumber = sumber,
                    selesai = { nav.popBackStack() }
                )
            }
            composable<RuteAsisten> { LayarAsisten() }
            composable<RuteProfil> { LayarProfil() }
        }
    }
}
