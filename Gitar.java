package com.mycompany.Studio;

/**
 * Kelas representasi instrumen Gitar yang merupakan turunan dari
 * {@link AlatMusik}.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class Gitar extends AlatMusik {

    /**
     * Jumlah senar gitar
     */
    private int jumlahSenar;

    /**
     * Konstruktor untuk membuat objek Gitar baru.
     *
     * @param namaAlat Nama model gitar
     * @param hargaSewa Biaya sewa per jam (Rp)
     * @param jumlahSenar Jumlah senar gitar
     * @param durasiSewa Durasi peminjaman (jam)
     */
    public Gitar(String namaAlat, int hargaSewa, int jumlahSenar, int durasiSewa) {
        super(namaAlat, hargaSewa, durasiSewa);
        this.jumlahSenar = jumlahSenar;
    }

    /**
     * Mengambil jumlah senar gitar.
     *
     * @return Jumlah senar
     */
    public int getJumlahSenar() {
        return jumlahSenar;
    }

    /**
     * Simulasi suara genjrengan gitar.
     */
    public void jreng() {
        System.out.println("Alat musik bernama " + namaAlat + " berbunyi JRENGGG dan memiliki jumlah senar sebanyak " + jumlahSenar + " senar.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Catatan tambahan: Ini adalah alat musik yang dimainkan dengan cara dipetik/digenjreng.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void mainkan() {
        System.out.println("Petik senar gitar...");
    }
}
