
package id.itera.ac.laporkampus.data

import id.itera.ac.laporkampus.model.Laporan
import id.itera.ac.laporkampus.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T
}

fun contohLaporan(id: Int) = Laporan(
    id,
    "Proyektor mati",
    "GKU 1 R201",
    null,
    status = StatusLaporan.Baru
)

class SumberLaporanPalsu : Sumber<Laporan> {

    override suspend fun semua(): List<Laporan> {
        delay(1000)
        return listOf(
            contohLaporan(1),
            contohLaporan(2),
            contohLaporan(3)
        )
    }

    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val laporanAwal = contohLaporan(id)

        emit(laporanAwal.copy(status = StatusLaporan.Baru))
        delay(500)

        emit(
            laporanAwal.copy(
                status = StatusLaporan.Diproses("Pak Halim")
            )
        )
        delay(500)

        emit(
            laporanAwal.copy(
                status = StatusLaporan.Selesai("Kabel HDMI diganti")
            )
        )
    }

    override suspend fun kirim(baru: Laporan): Laporan {
        delay(800)
        return baru
    }
}
