package model

fun main() {
    println("=== Langkah 1: Data class Laporan ===")
    val laporanAwal = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val laporanKoreksi = laporanAwal.copy(judul = "Proyektor mati total")
    println(laporanAwal.judul)
    println(laporanKoreksi.judul)
    println(laporanAwal == Laporan(7, "Proyektor mati", "GKU 1 R201", null))

    println("\n=== Langkah 2 & Tugas 2: Sealed class StatusLaporan + Ditolak ===")
    val daftarStatus = listOf(
        StatusLaporan.Baru,
        StatusLaporan.Diproses("Pak Joko"),
        StatusLaporan.Selesai("Proyektor sudah diganti"),
        StatusLaporan.Ditolak("Laporan duplikat")
    )
    daftarStatus.forEach { status ->
        println("${status.label()} -> warna: ${warna(status)}")
    }

    println("\n=== Langkah 3: Null safety ===")
    val laporan = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val foto: String? = laporan.fotoUrl
    val adaFotoSafe = foto?.isNotBlank()
    val teks = foto ?: "Belum ada foto"
    println("adaFoto (safe call ?.): $adaFotoSafe")
    println("teks (elvis ?:): $teks")

    // Demo bahaya operator !! (ditangkap agar program tetap lanjut)
    try {
        println(foto!!.length)
    } catch (e: NullPointerException) {
        println("foto!!.length memicu NullPointerException (berbahaya!)")
    }

    println("\n=== Langkah 4: Extension function & lambda ===")
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(id = 8, status = StatusLaporan.Diproses("Pak Joko"))
    val belum = listOf(a, b).filter { it.status is StatusLaporan.Baru }
    println(belum.map { it.ringkas() })
    println(b.status.label())

    println("\n=== Latihan di video: Tebak lalu buktikan ===")
    val bLatihan = a.copy(status = StatusLaporan.Diproses("Pak Joko"))
    println("a == b -> ${a == bLatihan}")
    println("a.status.label() -> ${a.status.label()}")
    println("b.status.label() -> ${bLatihan.status.label()}")
    println("a.fotoUrl?.length ?: 0 -> ${a.fotoUrl?.length ?: 0}")

    val x: String? = null
    println("Pertanyaan engsel (x?.length ?: -1) -> ${x?.length ?: -1}")

    println("\n=== Tugas Mandiri 3: Laporan.adaFoto() tanpa !! ===")
    val laporanTanpaFoto = Laporan(1, "AC bocor", "GKU 2 R101", null)
    val laporanFotoKosong = Laporan(2, "Lampu mati", "GKU 2 R102", "   ")
    val laporanDenganFoto = Laporan(3, "Kursi rusak", "GKU 2 R103", "https://kampus.ac.id/foto/3.jpg")
    println("${laporanTanpaFoto.ringkas()} | adaFoto = ${laporanTanpaFoto.adaFoto()}")
    println("${laporanFotoKosong.ringkas()} | adaFoto = ${laporanFotoKosong.adaFoto()}")
    println("${laporanDenganFoto.ringkas()} | adaFoto = ${laporanDenganFoto.adaFoto()}")

    println("\n=== Tugas Mandiri 4: Entitas tema kelompok ===")
    val peminjaman = PeminjamanFasilitas(
        id = 101,
        namaFasilitas = "Aula GKU 1",
        namaPeminjam = "HMIF ITERA",
        tanggalPeminjaman = "2026-12-10",
        catatan = null,
        suratIzinUrl = "https://kampus.ac.id/izin/101.pdf"
    )
    println(peminjaman)
}
