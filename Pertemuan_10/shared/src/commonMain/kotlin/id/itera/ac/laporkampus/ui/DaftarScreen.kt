
package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()

    Column {
        pesan?.let {
            PesanGagal(it, vm::segarkan)
        }
        LayarDaftar(laporan, bukaDetail, bukaForm)
    }
}
