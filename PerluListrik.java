package com.mycompany.Studio;

/**
 * Interface kontrak untuk perangkat instrumen musik yang memerlukan daya
 * listrik. Menyediakan standar metode pengoperasian daya dan tarif konsumsi
 * listrik.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public interface PerluListrik {

    /**
     * Menghubungkan perangkat ke stopkontak listrik studio.
     */
    void colokListrik();

    /**
     * Mengambil estimasi daya konsumsi listrik perangkat.
     *
     * @return Konsumsi daya dalam satuan Watt
     */
    int getDayaWatt();

    /**
     * Mengambil tarif biaya listrik per Watt.
     *
     * @return Tarif listrik per Watt
     */
    int tarifPerWatt();

    /**
     * Konstanta standar tarif listrik studio per Watt.
     */
    int TARIF_PER_WATT = 500;
}
