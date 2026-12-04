package model

/**
 * Entitas utama tema kelompok (Peminjaman Fasilitas Kampus).
 * Kolom wajib diisi bertipe non-null; hanya kolom yang memang boleh kosong yang ditandai nullable (?).
 */
data class PeminjamanFasilitas(
    val id: Int,
    val namaFasilitas: String,
    val namaPeminjam: String,
    val tanggalPeminjaman: String,
    val catatan: String? = null,
    val suratIzinUrl: String? = null
)
