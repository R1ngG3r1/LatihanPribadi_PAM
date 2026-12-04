
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable

@Composable
expect fun rememberPemberitahu(hasil: (Boolean) -> Unit): (String, String) -> Unit
