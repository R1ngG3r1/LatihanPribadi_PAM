
package id.itera.ac.laporkampus.ui

import kotlin.test.Test
import kotlin.test.assertFalse

class FormLaporanUiStateTest {

    @Test
    fun formKosongTidakBisaDikirim() {
        val state = FormLaporanUiState()
        assertFalse(state.bisaKirim)
    }

    @Test
    fun judulHanyaSpasiTidakBisaDikirim() {
        val state = FormLaporanUiState(
            judul = "   ",
            lokasi = "GKU 1 R201"
        )
        assertFalse(state.bisaKirim)
    }
}
