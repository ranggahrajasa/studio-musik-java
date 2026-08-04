package com.mycompany.Studio;

/**
 * Enumerasi preset model keyboard beserta atribut spesifikasi dan tarif harga
 * sewa standar.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public enum ModelKeyboard {

    YAMAHA_PSR("Yamaha PSR-SX900", 60000, 61),
    ROLAND_RD("Roland RD-2000", 90000, 88);

    /**
     * Nama resmi model keyboard
     */
    private final String namaModel;

    /**
     * Tarif sewa per jam (Rp)
     */
    private final int hargaSewa;

    /**
     * Jumlah tuts keyboard
     */
    private final int jumlahTuts;

    /**
     * Konstruktor privat Enum ModelKeyboard.
     *
     * @param namaModel Nama preset model keyboard
     * @param hargaSewa Biaya sewa per jam
     * @param jumlahTuts Jumlah tuts fisik
     */
    private ModelKeyboard(String namaModel, int hargaSewa, int jumlahTuts) {
        this.namaModel = namaModel;
        this.hargaSewa = hargaSewa;
        this.jumlahTuts = jumlahTuts;
    }

    /**
     * @return Nama model keyboard
     */
    public String getNamaModel() {
        return namaModel;
    }

    /**
     * @return Biaya sewa per jam
     */
    public int getHargaSewa() {
        return hargaSewa;
    }

    /**
     * @return Jumlah tuts fisik keyboard
     */
    public int getJumlahTuts() {
        return jumlahTuts;
    }
}
