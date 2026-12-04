
package id.itera.ac.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.itera.ac.laporkampus.data.Sumber
import id.itera.ac.laporkampus.data.pesanUntuk
import id.itera.ac.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import id.itera.ac.laporkampus.ui.DaftarUiState.Memuat
import id.itera.ac.laporkampus.ui.DaftarUiState.Berhasil
import id.itera.ac.laporkampus.ui.DaftarUiState.Gagal

class DaftarViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<DaftarUiState>(Memuat)

    val uiState = _uiState.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = Memuat

            _uiState.value = try {
                Berhasil(sumber.semua())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Gagal(pesanUntuk(e))
            }
        }
    }
}
