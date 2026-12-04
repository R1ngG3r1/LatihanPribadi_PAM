
package id.itera.ac.laporkampus.ui

import id.itera.ac.laporkampus.ai.AsistenLaporan
import id.itera.ac.laporkampus.ai.SaranLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException("kuota habis"))
}

class AsistenBerhasil : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.success(
            SaranLaporan(
                kategori = "AC",
                gedung = "GKU 1",
                urgensi = "Sedang",
                alasan = "AC rusak"
            )
        )
}

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun selesai() {
        Dispatchers.resetMain()
    }

    @Test
    fun kondisiAwalKosong() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenGagal())

        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenGagal())

        vm.minta("AC di GKU 1 rusak")
        advanceUntilIdle()

        assertTrue(vm.ui.value is AsistenUiState.Gagal)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenBerhasil())

        vm.minta("AC di GKU 1 rusak")
        advanceUntilIdle()

        val hasil = vm.ui.value
        assertTrue(hasil is AsistenUiState.Saran)
        assertEquals("AC", hasil.isi.kategori)
    }

    @Test
    fun abaikanMengembalikanKondisiKosong() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenBerhasil())

        vm.minta("AC di GKU 1 rusak")
        advanceUntilIdle()
        vm.abaikan()

        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }
}
