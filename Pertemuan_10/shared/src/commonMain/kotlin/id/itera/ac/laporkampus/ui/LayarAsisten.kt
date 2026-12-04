
package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.itera.ac.laporkampus.ai.AsistenPalsu
import id.itera.ac.laporkampus.ai.SaranLaporan

@Composable
fun LayarAsisten(
    vm: AsistenViewModel = viewModel { AsistenViewModel(AsistenPalsu()) },
    pakai: (String, SaranLaporan) -> Unit = { _, _ -> }
) {
    val ui by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }
    var pesan by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten laporan", fontSize = 24.sp)

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Text(
            "Jangan tulis NIM, nomor HP, atau nama orang. Teks ini diproses layanan AI.",
            fontSize = 12.sp
        )

        Button(
            onClick = {
                pesan = null
                vm.minta(deskripsi)
            },
            enabled = deskripsi.isNotBlank() && ui !is AsistenUiState.Memuat
        ) {
            Text("Minta saran")
        }

        when (val s = ui) {
            AsistenUiState.Kosong -> {}
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Gagal -> Text(s.pesan)
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                abaikan = {
                    pesan = "Saran diabaikan"
                    vm.abaikan()
                },
                pakai = {
                    pakai(deskripsi, it)
                    pesan = "Saran dipilih: ${it.kategori}, ${it.gedung}, ${it.urgensi}"
                    vm.abaikan()
                }
            )
        }

        pesan?.let { Text(it) }
    }
}
