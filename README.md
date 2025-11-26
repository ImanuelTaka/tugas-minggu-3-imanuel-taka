# Tugas Minggu 3 - Proyek Automasi Tes Swag Labs

Proyek ini berisi skrip automasi tes untuk situs web [Sauce Labs Swag Labs](https://www.saucedemo.com/), yang dibuat menggunakan Java, Selenium, dan TestNG.

## Deskripsi

Tujuan dari proyek ini adalah untuk memverifikasi fungsionalitas utama dari aplikasi e-commerce demo, termasuk:
- Login pengguna
- Menambahkan produk ke keranjang belanja
- Memvalidasi status keranjang setelah produk ditambahkan

Proyek ini menggunakan Page Object Model (POM) untuk penulisan tes yang bersih dan dapat dipelihara.

## Prasyarat

Pastikan perangkat Anda telah terinstal perangkat lunak berikut:
- [Java Development Kit (JDK) 21](https://www.oracle.com/java/technologies/downloads/#java21) atau yang lebih baru
- [Apache Maven](https://maven.apache.org/download.cgi)

## Cara Menjalankan Tes

1.  **Clone repositori ini:**
    ```bash
    git clone <URL_REPOSITORI_ANDA>
    cd tugas-minggu3
    ```

2.  **Jalankan tes menggunakan Maven:**
    Buka terminal atau command prompt di direktori root proyek, lalu jalankan perintah berikut:
    ```bash
    mvn clean test
    ```
    Maven akan secara otomatis mengunduh semua dependensi yang diperlukan dan menjalankan tes seperti yang dikonfigurasikan dalam file `src/test/resources/testng.xml`.

## Laporan Hasil Tes

Setelah eksekusi tes selesai, laporan akan dibuat di dalam direktori `target/surefire-reports/`.

-   **Laporan Detail**: Buka file `index.html` di browser Anda untuk melihat laporan TestNG yang interaktif.
-   **Laporan Emailable**: Buka file `emailable-report.html` untuk ringkasan hasil tes yang sederhana.

## Struktur Proyek

```
.
├── pom.xml                 # File konfigurasi Maven (dependensi dan build)
└── src
    ├── main
    │   └── java              # (Kosong) Kode aplikasi utama jika ada
    └── test
        ├── java              # Kode sumber tes
        │   └── juaracoding
        │       └── imanuel
        │           └── labs
        │               ├── pages         # Kelas Page Object untuk setiap halaman
        │               ├── listeners     # TestNG listeners (misalnya untuk screenshot)
        │               ├── BaseTest.java # Kelas dasar untuk setup dan teardown driver
        │               └── InventoryTest.java # Skenario tes untuk halaman inventaris
        └── resources
            └── testng.xml      # Konfigurasi suite tes TestNG
```
