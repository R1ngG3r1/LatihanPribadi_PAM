
package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.itera.ac.laporkampus.data.Sumber
import id.itera.ac.laporkampus.db.LaporKampusDb
import id.itera.ac.laporkampus.model.Laporan
import id.itera.ac.laporkampus.platform.rememberAmbilFoto

@Composable
fun FormLaporanScreen(
    sumber: Sumber<Laporan>,
    db: LaporKampusDb,
    selesai: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel(sumber, db) }
) {
    val state by vm.uiState.collectAsState()
    var foto by remember { mutableStateOf<ByteArray?>(null) }
    var pesanFoto by remember { mutableStateOf<String?>(null) }

    val ambilFoto = rememberAmbilFoto { hasil ->
        if (hasil != null) {
            foto = hasil
            pesanFoto = "Foto berhasil dipilih"
        } else {
            pesanFoto = "Tanpa foto, laporan tetap bisa dikirim."
        }
    }

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") selesai()
    }

    Column(Modifier.padding(16.dp)) {
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)

        Button(onClick = ambilFoto) {
            Text("Ambil foto bukti")
        }
        pesanFoto?.let { Text(it) }

        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim && !state.sedangMengirim
        ) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }

        TextButton(onClick = selesai) { Text("Batal") }
        state.pesan?.let { Text(it) }
    }
}
