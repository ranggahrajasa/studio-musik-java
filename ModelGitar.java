package com.mycompany.Studio;

/**
 * Enumerasi preset model gitar beserta atribut spesifikasi dan tarif harga sewa
 * standar.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public enum ModelGitar {

    STRATOCASTER("Fender Stratocaster", 50000, 6),
    LES_PAUL("Gibson Les Paul", 75000, 6),
    SUPERSTRAT("Ibanez Superstrat", 70000, 6);

    /**
     * Nama resmi model gitar
     */
    private final String namaModel;

    /**
     * Tarif sewa per jam (Rp)
     */
    private final int hargaSewa;

    /**
     * Jumlah senar gitar
     */
    private final int jumlahSenar;

    /**
     * Konstruktor privat Enum ModelGitar.
     *
     * @param namaModel Nama preset model gitar
     * @param hargaSewa Biaya sewa per jam
     * @param jumlahSenar Jumlah senar
     */
    private ModelGitar(String namaModel, int hargaSewa, int jumlahSenar) {
        this.namaModel = namaModel;
        this.hargaSewa = hargaSewa;
        this.jumlahSenar = jumlahSenar;
    }

    /**
     * @return Nama model gitar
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
     * @return Jumlah senar gitar
     */
    public int getJumlahSenar() {
        return jumlahSenar;
    }
}
