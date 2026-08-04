package com.mycompany.Studio;

import java.util.List;

/**
 * Pengelola operasional dan kalkulasi finansial Studio Musik. Memanfaatkan Java
 * Stream API untuk pemrosesan data secara efisien dan fungsional.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class ManajerStudio {

    /**
     * Menghitung total akumulasi biaya sewa dari seluruh instrumen yang
     * terdaftar di dalam rak, termasuk biaya perawatan/tambahan per spesifikasi
     * instrumen.
     *
     * @param rak List penampung instrumen musik yang disewa
     * @return Total biaya sewa keseluruhan (Rp)
     */
    public int hitungTotalSewa(List<AlatMusik> rak) {
        return rak.stream()
                .mapToInt(alat -> {
                    int total = alat.hargaSewa * alat.durasiSewa;
                    if (alat instanceof Gitar) {
                        int tambahan = 5000 * ((Gitar) alat).getJumlahSenar();
                        total = total + tambahan;
                    } else if (alat instanceof Keyboard) {
                        total = total + 10000;
                    }
                    return total;
                })
                .sum();
    }

    /**
     * Menghitung total tagihan konsumsi daya listrik dari instrumen yang
     * memerlukan listrik.
     *
     * @param rak List penampung instrumen musik
     * @return Total estimasi tagihan listrik (Rp)
     */
    public int hitungTotalTagihanListrik(List<AlatMusik> rak) {
        return rak.stream()
                .filter(alat -> alat instanceof PerluListrik)
                .mapToInt(alat -> {
                    PerluListrik perangkatListrik = (PerluListrik) alat;
                    return perangkatListrik.getDayaWatt() * perangkatListrik.tarifPerWatt() * alat.durasiSewa;
                })
                .sum();
    }

    /**
     * Melakukan verifikasi koneksi seluruh perangkat yang memerlukan daya
     * listrik ke stopkontak.
     *
     * @param daftarColokan List perangkat berdaya listrik
     */
    public void cekSemuaColokanListrik(List<PerluListrik> daftarColokan) {
        for (PerluListrik daftar : daftarColokan) {
            daftar.colokListrik();
        }
    }

    /**
     * Menyaring dan mencetak daftar nama instrumen musik akustik / non-listrik.
     *
     * @param rak List penampung instrumen musik
     */
    public void cetakAlatTanpaListrik(List<AlatMusik> rak) {
        rak.stream()
                .filter(alat -> !(alat instanceof PerluListrik))
                .forEach(alat -> System.out.println("Alat Tanpa Listrik: " + alat.namaAlat));
    }
}
