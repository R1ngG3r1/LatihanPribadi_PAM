
package id.itera.ac.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.itera.ac.laporkampus.ai.AsistenLaporan
import io.ktor.client.plugins.ResponseException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AsistenViewModel(
    private val asisten: AsistenLaporan
) : ViewModel() {
    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui = _ui.asStateFlow()

    fun minta(deskripsi: String) = viewModelScope.launch {
        _ui.value = AsistenUiState.Memuat

        _ui.value = asisten.sarankan(deskripsi).fold(
            onSuccess = { AsistenUiState.Saran(it) },
            onFailure = {
                if (it is CancellationException) throw it

                val pesan = when (it) {
                    is ResponseException -> "Gemini gagal: HTTP ${it.response.status.value}"
                    else -> "Gemini gagal: ${it::class.simpleName ?: "Kesalahan tidak diketahui"}"
                }
                AsistenUiState.Gagal(pesan)
            }
        )
    }

    fun abaikan() {
        _ui.value = AsistenUiState.Kosong
    }
}
