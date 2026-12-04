
package id.itera.ac.laporkampus.data

import id.itera.ac.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberUji : Sumber<Laporan> {
    val terkirim = mutableListOf<Laporan>()
    var gagal = false

    override suspend fun semua(): List<Laporan> =
        terkirim.toList()

    override suspend fun ambil(id: Int): Laporan =
        terkirim.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        emit(ambil(id))
    }

    override suspend fun kirim(baru: Laporan): Laporan {
        if (gagal) error("internet kampus mati")

        val hasil = baru.copy(id = terkirim.size + 1)
        terkirim += hasil
        return hasil
    }
}
