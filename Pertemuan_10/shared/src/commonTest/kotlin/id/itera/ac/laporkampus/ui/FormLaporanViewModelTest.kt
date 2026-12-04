
package id.itera.ac.laporkampus.ui

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.itera.ac.laporkampus.data.SumberUji
import id.itera.ac.laporkampus.db.LaporKampusDb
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

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private lateinit var sumber: SumberUji
    private lateinit var driver: JdbcSqliteDriver
    private lateinit var db: LaporKampusDb

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(dispatcher)
        sumber = SumberUji()

        driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        db = LaporKampusDb(driver)
    }

    @AfterTest
    fun selesai() {
        driver.close()
        Dispatchers.resetMain()
    }

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest(dispatcher) {
        val vm = FormLaporanViewModel(sumber, db)

        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()

        advanceUntilIdle()

        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
        assertEquals("Laporan terkirim", vm.uiState.value.pesan)
    }

    @Test
    fun kirimGagalMempertahankanForm() = runTest(dispatcher) {
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber, db)

        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()

        advanceUntilIdle()

        assertEquals(0, sumber.terkirim.size)
        assertEquals("AC mati", vm.uiState.value.judul)
        assertEquals("GKU 1 R201", vm.uiState.value.lokasi)
    }
}
