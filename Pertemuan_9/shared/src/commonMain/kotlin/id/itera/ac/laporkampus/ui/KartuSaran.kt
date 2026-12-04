
package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.itera.ac.laporkampus.ai.SaranLaporan

@Composable
fun KartuSaran(
    saran: SaranLaporan,
    pakai: (SaranLaporan) -> Unit,
    abaikan: () -> Unit
) {
    var kategori by remember(saran) { mutableStateOf(saran.kategori) }
    var gedung by remember(saran) { mutableStateOf(saran.gedung) }
    var urgensi by remember(saran) { mutableStateOf(saran.urgensi) }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Saran AI")

        OutlinedTextField(
            value = kategori,
            onValueChange = { kategori = it },
            label = { Text("Kategori") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = gedung,
            onValueChange = { gedung = it },
            label = { Text("Gedung") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = urgensi,
            onValueChange = { urgensi = it },
            label = { Text("Urgensi") },
            modifier = Modifier.fillMaxWidth()
        )

        if (saran.alasan.isNotBlank()) {
            Text("Alasan: ${saran.alasan}")
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = abaikan) {
                Text("Abaikan")
            }

            Button(onClick = {
                pakai(saran.copy(
                    kategori = kategori,
                    gedung = gedung,
                    urgensi = urgensi
                ))
            }) {
                Text("Pakai")
            }
        }
    }
}
