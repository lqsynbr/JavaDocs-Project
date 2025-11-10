// File: Mahasiswa.java
// Nama: Luqsiyana Bariq Raihan
// NIM : 10122328
// Kelas: IF-9

/**
 * [Anda harus mengisi deskripsi kelas di sini.
 * Contoh: Kelas ini mewakili data seorang mahasiswa.]
 */
public class Mahasiswa {

    private String nama;
    private String nim;

    /**
     * [Anda harus mengisi deskripsi konstruktor di sini.
     * Contoh: Membuat objek Mahasiswa baru.]
     *
     * @param namaLengkap [Isi deskripsi parameter ini]
     * @param nomorInduk  [Isi deskripsi parameter ini]
     */
    public Mahasiswa(String namaLengkap, String nomorInduk) {
        this.nama = namaLengkap;
        this.nim = nomorInduk;
    }

    /**
     * [Anda harus mengisi deskripsi metode di sini.
     * Contoh: Mengambil nama lengkap mahasiswa.]
     *
     * @return [Isi deskripsi nilai kembalian]
     */
    public String getNama() {
        return this.nama;
    }

    /**
     * [Anda harus mengisi deskripsi metode di sini.
     * Contoh: Mengambil Nomor Induk Mahasiswa.]
     *
     * @return [Isi deskripsi nilai kembalian]
     */
    public String getNim() {
        return this.nim;
    }

    /**
     * [Anda harus mengisi deskripsi metode di sini.
     * Contoh: Menampilkan informasi mahasiswa ke konsol.]
     */
    public void printInfo() {
        System.out.println("Nama : " + this.nama);
        System.out.println("NIM  : " + this.nim);
    }
}
