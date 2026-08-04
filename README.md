# 🎸 Studio Musik Management System (Java Console App)

Sistem Informasi Manajemen Sewa dan Operasional Studio Musik berbasis **Java Console Application**. Proyek ini dirancang untuk mensimulasikan pendataan inventaris, pemilihan model instrumen via preset, pencarian katalog cepat, hingga kalkulasi otomatis estimasi tagihan listrik operasional studio.

---

## 🛠️ Fitur Utama
- **Preset Model via Enum:** Pemilihan instrumen (`ModelGitar`, `ModelKeyboard`) menggunakan enum ber-atribut untuk mencegah kesalahan input manual.
- **Pencarian Katalog Cepat:** Fitur pencarian instrumen terintegrasi menggunakan struktur data `HashMap` berbasis kode pendaftaran.
- **Kalkulasi Fungsional (Stream API):** Perhitungan total biaya rental dan daya konsumsi listrik secara fungsional menggunakan Java Stream API.
- **Input Validation & Exception Handling:** Penanganan kesalahan input interaktif untuk menjamin kestabilan jalannya program.

---

## 🏗️ Arsitektur & Pola Desain (OOP)
Proyek ini mengimplementasikan prinsip-prinsip Object-Oriented Programming:
- **Abstraction & Inheritance:** `AlatMusik` sebagai *abstract class* induk bagi `Gitar` dan `Keyboard`.
- **Interface:** `PerluListrik` sebagai kontrak bagi instrumen yang membutuhkan daya listrik.
- **Polymorphism:** Penanganan tipe objek dinamis pada eksekusi runtime.
- **Encapsulation:** Penguncian atribut sensitif menggunakan akses kontrol dan method *getter/setter*.

---

## 👨‍💻 Developer
**Ranggah Rajasa Rudiwangsa**

---

## 🚀 Cara Menjalankan Program
1. Clone repositori ini:
   ```bash
   git clone [https://github.com/ranggahrajasa/studio-musik-java.git](https://github.com/ranggahrajasa/studio-musik-java.git)
2. Buka proyek menggunakan NetBeans / IntelliJ IDEA / VS Code.
3. Jalankan file utama: com.mycompany.Studio.MainInventaris.java.
