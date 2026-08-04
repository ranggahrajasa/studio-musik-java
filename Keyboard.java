package com.mycompany.Studio;

/**
 * Kelas representasi instrumen Keyboard yang merupakan turunan dari
 * {@link AlatMusik} serta mengimplementasikan interface {@link PerluListrik}.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class Keyboard extends AlatMusik implements PerluListrik {

    /**
     * Jumlah tuts pada keyboard
     */
    private final int jumlahTuts;

    /**
     * Konstruktor untuk membuat objek Keyboard baru.
     *
     * @param namaAlat Nama model keyboard
     * @param hargaSewa Biaya sewa per jam (Rp)
     * @param jumlahTuts Jumlah tuts fisik keyboard
     * @param durasiSewa Durasi peminjaman (jam)
     */
    public Keyboard(String namaAlat, int hargaSewa, int jumlahTuts, int durasiSewa) {
        super(namaAlat, hargaSewa, durasiSewa);
        this.jumlahTuts = jumlahTuts;
    }

    /**
     * Simulasi suara instrumen keyboard.
     */
    public void ting() {
        System.out.println("Alat musik bernama " + namaAlat + " berbunyi TINGGG dan memiliki jumlah tuts sebanyak " + jumlahTuts + " tuts.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Catatan tambahan: Ini adalah alat musik yang dimainkan dengan cara dipencet.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void mainkan() {
        System.out.print("Tekan tuts keyboard...");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void colokListrik() {
        System.out.println(namaAlat + " berhasil dicolok ke stopkontak studio.");
    }

    /**
     * {@inheritDoc}
     *
     * @return Konsumsi daya tetap 45 Watt
     */
    @Override
    public int getDayaWatt() {
        return 45;
    }

    /**
     * {@inheritDoc}
     *
     * @return Tarif tetap berdasarkan {@link PerluListrik#TARIF_PER_WATT}
     */
    @Override
    public int tarifPerWatt() {
        return TARIF_PER_WATT;
    }
}
