
package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun PesanGagal(
    pesan: String,
    onCobaLagi: () -> Unit
) {
    Column {
        Text(pesan)

        Button(onClick = onCobaLagi) {
            Text("Coba lagi")
        }
    }
}
