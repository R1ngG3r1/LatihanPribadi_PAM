
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable

@Composable
expect fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit
