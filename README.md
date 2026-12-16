Pet Adoption Management System

Aplikasi desktop berbasis Java Swing untuk mengelola data hewan, adopter, dan pengajuan adopsi di sebuah shelter hewan. Proyek ini disusun sebagai tugas Ujian Akhir Semester mata kuliah Pemrograman Berorientasi Objek (INF124308), Program Studi S1 Informatika, UPN "Veteran" Jakarta, tahun 2026.

Fitur utama aplikasi ini meliputi:

- Pengelolaan data hewan untuk 8 jenis hewan (kucing, anjing, kelinci, hamster, burung, ikan, ular, dan kura-kura), termasuk biaya adopsi dan info perawatan yang berbeda untuk setiap jenis
- Pencatatan vaksin untuk hewan yang dapat divaksin
- Pendaftaran adopter dengan pengecekan NIK agar tidak terdaftar dua kali
- Pembuatan pengajuan adopsi beserta proses persetujuan dan penolakannya
- Ringkasan jumlah hewan berdasarkan status di menu utama

Anggota kelompok:

| Nama | Bagian |
|---|---|
| Aniqah Raniah Ramadhani Lakare | Model dan desain (class domain, class diagram, table model) |
| Septi Astuti | Logika dan data (exception, repository, service, data contoh) |
| Alyaa Hikari Susanto | GUI (form, event handler, integrasi, pengujian) |

Teknologi yang digunakan adalah Java 21 (JDK 21), Java Swing untuk antarmuka, dan Apache Maven untuk pengelolaan project.

Cara menjalankan program:

1. Pastikan JDK 21 sudah terpasang.
2. Clone repository ini.
   ```
   git clone https://github.com/alyaahikaris/pet-adoption-management-system.git
   ```
3. Buka folder project di NetBeans, IntelliJ IDEA, atau VS Code (dengan Extension Pack for Java). Project akan terbaca otomatis sebagai project Maven.
4. Jalankan class `petadoption.app.Main`. Di NetBeans, cukup tekan F6.

Saat aplikasi dibuka, data contoh berisi 8 hewan, 2 adopter, dan 2 pengajuan akan langsung dimuat. Data disimpan di memori, sehingga semua perubahan akan hilang ketika aplikasi ditutup.

Struktur package di dalam `src/main/java/petadoption`:

| Package | Isi |
|---|---|
| `app` | `Main` sebagai titik masuk program dan `AppContext` yang menyiapkan repository, service, serta data contoh |
| `model` | Class domain: `Hewan` beserta 8 subclass, `Adopter`, `PengajuanAdopsi`, `RekamMedis`, `CatatanMedis`, enum, dan interface |
| `exception` | Custom exception dengan induk `PetAdoptionException` |
| `repository` | Interface `Repository` dan implementasinya, `InMemoryRepository` |
| `service` | `HewanService`, `AdopterService`, `PengajuanService`, dan `HewanFactory` yang berisi aturan bisnis |
| `gui` | Empat form Swing beserta table model |

Alur kerja aplikasi mengikuti arsitektur berlapis: form GUI hanya mengambil input dan memanggil service, service menjalankan validasi dan aturan bisnis, lalu repository menyimpan data.
