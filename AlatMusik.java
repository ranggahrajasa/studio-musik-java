package com.mycompany.Studio;

/**
 * Kelas abstrak utama yang bertindak sebagai cetak biru (blueprint) bagi
 * seluruh jenis instrumen musik di Studio Kuze.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public abstract class AlatMusik {

    /**
     * Nama model instrumen musik
     */
    protected String namaAlat;

    /**
     * Biaya sewa per jam dalam Rupiah
     */
    protected int hargaSewa;

    /**
     * Lama durasi sewa dalam jam
     */
    protected int durasiSewa;

    /**
     * Konstruktor utama untuk menginisialisasi atribut dasar alat musik.
     *
     * @param namaAlat Nama model instrumen musik
     * @param hargaSewa Biaya sewa per jam (Rp)
     * @param durasiSewa Durasi sewa (jam)
     */
    public AlatMusik(String namaAlat, int hargaSewa, int durasiSewa) {
        this.namaAlat = namaAlat;
        this.hargaSewa = hargaSewa;
        this.durasiSewa = durasiSewa;
    }

    /**
     * Menampilkan informasi dasar spesifikasi dan biaya sewa instrumen.
     */
    public void tampilkanInfo() {
        System.out.println("Nama alat: " + namaAlat + " | Biaya sewa: Rp." + hargaSewa + "/jam");
    }

    /**
     * Method abstrak untuk mendefinisikan aksi saat instrumen dimainkan.
     */
    public abstract void mainkan();

    /**
     * Mencetak header standar aplikasi studio musik.
     */
    public final void cetakHeaderStudio() {
        System.out.println("=== APLIKASI STUDIO MUSIK KUZE ===");
    }
}
