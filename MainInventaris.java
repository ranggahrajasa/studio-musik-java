package com.mycompany.Studio;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

/**
 * Kelas eksekusi utama (Main Entry Point) untuk sistem pendataan sewa dan
 * transaksi studio musik. Memuat antarmuka konsol interaktif, penanganan
 * validasi input, pencarian katalog, dan pelaporan biaya.
 *
 * @author Ranggah Rajasa Rudiwangsa
 * @version 1.0
 */
public class MainInventaris {

    /**
     * Helper method untuk membaca input integer dari konsol secara aman dengan
     * penanganan proteksi eror tipe data.
     *
     * @param input Scanner konsol aktif
     * @param pesan Teks petunjuk input untuk pengguna
     * @return Angka bulat valid hasil input pengguna
     */
    public static int bacaAngkaValid(Scanner input, String pesan) {
        while (true) {
            try {
                System.out.println(pesan);
                int angka = input.nextInt();
                input.nextLine();
                return angka;
            } catch (Exception e) {
                System.out.println("[ERROR] Input harus berupa angka bulat! Silahkan coba lagi.");
                input.nextLine();
            }
        }
    }

    /**
     * Alur eksekusi utama aplikasi.
     *
     * @param args Argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PENDATAAN SEWA ALAT MUSIK ===");
        System.out.println("Masukkan data alat musik: ");

        ManajerStudio manajer = new ManajerStudio();

        List<AlatMusik> rakStudio = new ArrayList<>();
        Map<String, AlatMusik> katalogStudio = new HashMap<>();
        List<String> kodeAlat = new ArrayList<>();
        int indexAlat = 1;
        int indexGitar = 1;
        int indexKeyboard = 1;

        boolean error = true;
        while (error) {
            System.out.println("--- Data Alat Musik ke-" + indexAlat + " ---");
            System.out.println("Pilih jenis alat musik: ");
            System.out.println("1 = Gitar");
            System.out.println("2 = Keyboard");
            String jenisAlat = input.nextLine();
            KategoriAlat kategori = null;

            if (jenisAlat.equalsIgnoreCase("1")) {
                kategori = KategoriAlat.GITAR;
            } else if (jenisAlat.equalsIgnoreCase("2")) {
                kategori = KategoriAlat.KEYBOARD;
            } else {
                System.out.println("Pilihan tidak valid!");
                System.out.println("Masukkan kembali data!");
                System.out.println("-------------------------------");
                error = true;
                continue;
            }

            error = false;

            if (kategori == KategoriAlat.GITAR) {
                boolean salah = true;
                while (salah) {
                    System.out.println("Pilih model gitar: ");
                    System.out.println("1. Fender Stratocaster (Rp50.000/jam | 6 Senar)");
                    System.out.println("2. Gibson Les Paul (Rp75.000/jam | 6 Senar)");
                    System.out.println("3. Ibanez Superstrat (Rp70.000/jam | 6 Senar)");
                    String pilihan = input.nextLine();
                    ModelGitar gitar;
                    if (pilihan.equalsIgnoreCase("1")) {
                        gitar = ModelGitar.STRATOCASTER;
                    } else if (pilihan.equalsIgnoreCase("2")) {
                        gitar = ModelGitar.LES_PAUL;
                    } else if (pilihan.equalsIgnoreCase("3")) {
                        gitar = ModelGitar.SUPERSTRAT;
                    } else {
                        System.out.println("Pilihan tidak valid!");
                        System.out.println("Masukkan kembali data!");
                        System.out.println("-------------------------------");
                        salah = true;
                        continue;
                    }
                    int biayaSewa = gitar.getHargaSewa();
                    int jumlahSenar = gitar.getJumlahSenar();
                    int durasiSewa = bacaAngkaValid(input, "Masukkan durasi sewa: ");
                    kodeAlat.add(String.format("GTR-%02d", indexGitar));
                    rakStudio.add(new Gitar(gitar.getNamaModel(), biayaSewa, jumlahSenar, durasiSewa));
                    katalogStudio.put(kodeAlat.get(indexAlat - 1), rakStudio.get(indexAlat - 1));
                    indexAlat++;
                    indexGitar++;
                    salah = false;
                }

            } else if (kategori == KategoriAlat.KEYBOARD) {
                boolean salah = true;
                while (salah) {
                    System.out.println("Masukkan jenis keyboard: ");
                    System.out.println("1. Yamaha PSR-SX900 (Rp60.000/jam | 61 Tuts)");
                    System.out.println("2. Roland RD-2000 (Rp.90.000/jam | 81 Tuts");
                    String pilihan = input.nextLine();
                    ModelKeyboard keyboard;
                    if (pilihan.equalsIgnoreCase("1")) {
                        keyboard = ModelKeyboard.YAMAHA_PSR;
                    } else if (pilihan.equalsIgnoreCase("2")) {
                        keyboard = ModelKeyboard.ROLAND_RD;
                    } else {
                        System.out.println("Pilihan tidak valid!");
                        System.out.println("Masukkan kembali data!");
                        System.out.println("-------------------------------");
                        salah = true;
                        continue;

                    }
                    int biayaSewa = keyboard.getHargaSewa();
                    int jumlahTuts = keyboard.getJumlahTuts();
                    int durasiSewa = bacaAngkaValid(input, "Masukkan durasi sewa: ");
                    kodeAlat.add(String.format("KBD-%02d", indexKeyboard));
                    rakStudio.add(new Keyboard(keyboard.getNamaModel(), biayaSewa, jumlahTuts, durasiSewa));
                    katalogStudio.put(kodeAlat.get(indexAlat - 1), rakStudio.get(indexAlat - 1));
                    indexAlat++;
                    indexKeyboard++;
                    salah = false;
                }
            }

            System.out.println("Apakah masih mau menambahkan data?");
            System.out.println("A = Ya");
            System.out.println("Huruf bebas = Tidak");
            String tambahData = input.nextLine();
            if (tambahData.equalsIgnoreCase("A")) {
                error = true;
            }

        }

        System.out.println("----------------------------------------");

        List<PerluListrik> daftarColokan = new ArrayList<>();

        indexAlat = 0;
        for (AlatMusik alat : rakStudio) {
            alat.tampilkanInfo();
            if (alat instanceof PerluListrik) {
                PerluListrik perangkatListrik = (PerluListrik) alat;
                daftarColokan.add(perangkatListrik);
                perangkatListrik.colokListrik();
                System.out.println("Daya konsumsi listrik: " + perangkatListrik.getDayaWatt() + " Watt.");
            }
            if (alat instanceof Gitar) {
                Gitar gitarDadakan = (Gitar) alat;
                gitarDadakan.jreng();
            } else if (alat instanceof Keyboard) {
                Keyboard keyboardDadakan = (Keyboard) alat;
                keyboardDadakan.ting();
            }
            System.out.println("Kode alat musik: " + kodeAlat.get(indexAlat));
            System.out.println("----------------------------------------");
            indexAlat++;
        }

        manajer.cekSemuaColokanListrik(daftarColokan);

        int totalPendapatan = manajer.hitungTotalSewa(rakStudio);
        System.out.println("Total pendapatan studio: Rp." + totalPendapatan + " | Note: Pendapatan sudah termasuk biaya perawatan.");
        int totalListrik = manajer.hitungTotalTagihanListrik(rakStudio);
        System.out.println("Total biaya listrik studio: Rp. " + totalListrik + ".");

        System.out.println("----------------------------------------");

        System.out.println("=== FITUR PENCARIAN KATALOG ===");
        System.out.println("Masukkan kode nomor alat yang ingin dicari: ");
        String cariKode = input.nextLine();

        AlatMusik hasilCari = katalogStudio.get(cariKode);

        if (hasilCari != null) {
            System.out.println("Alat musik ditemukan!");
            hasilCari.tampilkanInfo();
        } else {
            System.out.println("Alat musik tidak ditemukan.");
        }

        manajer.cetakAlatTanpaListrik(rakStudio);
    }
}
