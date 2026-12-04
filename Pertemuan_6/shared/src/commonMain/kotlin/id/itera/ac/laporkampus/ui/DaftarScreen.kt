
package id.itera.ac.laporkampus.ui

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import id.itera.ac.laporkampus.ui.DaftarUiState.Memuat
import id.itera.ac.laporkampus.ui.DaftarUiState.Berhasil
import id.itera.ac.laporkampus.ui.DaftarUiState.Gagal

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    when (val s = state) {
        Memuat -> CircularProgressIndicator()

        is Berhasil ->
            LayarDaftar(s.laporan, bukaDetail, bukaForm)

        is Gagal ->
            PesanGagal(s.pesan, vm::muat)
    }
}
