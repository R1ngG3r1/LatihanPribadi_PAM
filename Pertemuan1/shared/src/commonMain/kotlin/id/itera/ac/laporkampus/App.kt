package id.itera.ac.laporkampus

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import laporkampus.shared.generated.resources.Res
import laporkampus.shared.generated.resources.compose_multiplatform

@Composable
fun App() = MaterialTheme {
    var tampil by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        Text("Hafidz Raihan Putra Anfa")
        Button(onClick = { tampil = !tampil }) {
            Text("Halo")
        }
        AnimatedVisibility(tampil) { Text(sapaan())}
    }
}