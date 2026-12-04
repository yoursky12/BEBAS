package model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LaporanModelTest {

    @Test
    fun dataClassCopyDanKesamaanIsi() {
        val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
        val b = a.copy(judul = "Proyektor mati total")

        assertEquals("Proyektor mati", a.judul)
        assertEquals("Proyektor mati total", b.judul)
        assertEquals(StatusLaporan.Baru, a.status)
        assertTrue(a == Laporan(7, "Proyektor mati", "GKU 1 R201", null))
    }

    @Test
    fun warnaDanLabelSemuaStatusTermasukDitolak() {
        assertEquals("abu-abu", warna(StatusLaporan.Baru))
        assertEquals("kuning", warna(StatusLaporan.Diproses("Pak Joko")))
        assertEquals("hijau", warna(StatusLaporan.Selesai("Selesai diperbaiki")))
        assertEquals("merah", warna(StatusLaporan.Ditolak("Laporan duplikat")))

        assertEquals("Menunggu petugas", StatusLaporan.Baru.label())
        assertEquals("Ditangani Pak Joko", StatusLaporan.Diproses("Pak Joko").label())
        assertEquals("Selesai: Selesai diperbaiki", StatusLaporan.Selesai("Selesai diperbaiki").label())
        assertEquals("Ditolak: Laporan duplikat", StatusLaporan.Ditolak("Laporan duplikat").label())
    }

    @Test
    fun ringkasFilterDanLatihanVideo() {
        val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
        val b = a.copy(status = StatusLaporan.Diproses("Pak Joko"))

        assertFalse(a == b)
        assertEquals("Menunggu petugas", a.status.label())
        assertEquals("Ditangani Pak Joko", b.status.label())
        assertEquals(0, a.fotoUrl?.length ?: 0)

        val x: String? = null
        assertEquals(-1, x?.length ?: -1)

        val belum = listOf(a, b.copy(id = 8)).filter { it.status is StatusLaporan.Baru }
        assertEquals(listOf("#7 Proyektor mati, GKU 1 R201"), belum.map { it.ringkas() })
    }

    @Test
    fun adaFotoAmanTanpaBangOperator() {
        val nullFoto = Laporan(1, "AC bocor", "GKU 1", null)
        val kosongFoto = Laporan(2, "Lampu mati", "GKU 1", "")
        val spasiFoto = Laporan(3, "Pintu rusak", "GKU 1", "   ")
        val validFoto = Laporan(4, "Kursi patah", "GKU 1", "https://kampus.ac.id/foto.jpg")

        assertFalse(nullFoto.adaFoto())
        assertFalse(kosongFoto.adaFoto())
        assertFalse(spasiFoto.adaFoto())
        assertTrue(validFoto.adaFoto())
    }

    @Test
    fun entitasTemaKelompokPeminjamanFasilitas() {
        val peminjaman = PeminjamanFasilitas(
            id = 1,
            namaFasilitas = "Aula GKU 1",
            namaPeminjam = "HMIF ITERA",
            tanggalPeminjaman = "2026-12-10"
        )

        assertEquals(1, peminjaman.id)
        assertEquals("Aula GKU 1", peminjaman.namaFasilitas)
        assertEquals(null, peminjaman.catatan)
        assertEquals(null, peminjaman.suratIzinUrl)
    }
}
