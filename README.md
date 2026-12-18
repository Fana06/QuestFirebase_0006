# QuestFirebase

Aplikasi Manajemen Data Siswa berbasis Android yang dikembangkan menggunakan Kotlin, Jetpack Compose, MVVM Architecture, Navigation Compose, dan Firebase Cloud Firestore.

## Identitas Proyek

| Informasi | Detail |
|---|---|
| Nama aplikasi | QuestFirebase |
| Package Name | `com.fana06.questfirebase` |
| Application ID | `com.fana06.questfirebase` |
| Bahasa pemrograman | Kotlin |
| UI Framework | Jetpack Compose |
| Design System | Material 3 |
| Arsitektur | MVVM |
| Database | Firebase Cloud Firestore |
| Navigation | Navigation Compose |
| Minimum Android | Android 7.0 (API 24) |

## Fitur Utama

1. **Daftar Siswa:** Menampilkan data siswa dari Cloud Firestore dan menyediakan tampilan ketika data masih kosong.
2. **Tambah Siswa:** Menambahkan data siswa melalui formulir dengan validasi nama, alamat, dan nomor telepon.
3. **Detail Siswa:** Menampilkan informasi siswa berdasarkan ID.
4. **Edit Siswa:** Memperbarui data siswa yang tersimpan di Firestore.
5. **Hapus Siswa:** Menghapus data dengan dialog konfirmasi.
6. **UI State:** Menangani kondisi loading, success, dan error.

## Teknologi

- Kotlin 2.0.21
- Android Gradle Plugin 8.7.3
- Jetpack Compose
- Material 3
- Navigation Compose 2.8.5
- Firebase BOM 33.7.0
- Firebase Cloud Firestore
- Google Services Plugin 4.4.2
- Java 17

## Arsitektur Aplikasi

Aplikasi menerapkan pola Model-View-ViewModel (MVVM) dengan Repository Pattern.

- **Model:** Mengelola struktur data siswa.
- **View:** Menampilkan halaman dan menerima interaksi pengguna.
- **ViewModel:** Mengelola state dan logika presentasi.
- **Repository:** Menangani operasi data dengan Firebase Firestore.
- **ContainerApp:** Menyediakan dependensi repository untuk aplikasi.

## Struktur Direktori

```text
com.fana06.questfirebase/
├── MainActivity.kt
├── modeldata/
│   └── Siswa.kt
├── repositori/
│   ├── ContainerApp.kt
│   └── RepositorySiswa.kt
├── ui/
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── view/
│   ├── HalamanHome.kt
│   ├── HalamanEntry.kt
│   ├── HalamanDetail.kt
│   ├── HalamanEdit.kt
│   ├── SiswaTopAppBar.kt
│   ├── controlNavigasi/
│   │   └── PetaNavigasi.kt
│   └── route/
│       ├── DestinasiHome.kt
│       ├── DestinasiEntry.kt
│       ├── DestinasiDetail.kt
│       ├── DestinasiEdit.kt
│       └── DestinasiNavigasi.kt
└── viewmodel/
    ├── HomeViewModel.kt
    ├── EntryViewModel.kt
    ├── DetailViewModel.kt
    ├── EditViewModel.kt
    └── PenyediaViewModel.kt
```

## Persyaratan

Sebelum menjalankan proyek, pastikan perangkat pengembangan telah memiliki:

- Android Studio.
- JDK 17.
- Android SDK dengan API 35.
- Koneksi internet.
- Akun Google untuk konfigurasi Firebase.

## Instalasi dan Konfigurasi

1. Clone repository:

```bash
git clone https://github.com/Fana06/QuestFirebase_0006.git
```

2. Buka folder proyek melalui Android Studio.
3. Tunggu proses Gradle Sync selesai.
4. Buat proyek Firebase sendiri melalui Firebase Console.
5. Tambahkan aplikasi Android dengan package name:

```text
com.fana06.questfirebase
```

6. Unduh `google-services.json` dari Firebase Console.
7. Letakkan file tersebut di direktori:

```text
app/google-services.json
```

8. Aktifkan Cloud Firestore pada proyek Firebase.
9. Jalankan aplikasi menggunakan emulator atau perangkat Android.

**Catatan:** File `google-services.json` tidak disertakan dalam repository. Setiap pengguna harus menggunakan konfigurasi Firebase miliknya sendiri.

## Menjalankan Aplikasi

Melalui Android Studio:

1. Pilih konfigurasi aplikasi `app`.
2. Pilih emulator atau perangkat Android.
3. Klik tombol **Run**.

Atau melalui terminal:

```bash
./gradlew assembleDebug
```

Untuk Windows PowerShell:

```powershell
.\gradlew.bat assembleDebug
```

## Build APK

Jalankan perintah:

```powershell
.\gradlew.bat assembleDebug
```

Hasil APK dapat ditemukan pada:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Database

Aplikasi menggunakan Firebase Cloud Firestore sebagai penyimpanan data siswa. Operasi data meliputi:

- Create: Menambahkan data siswa.
- Read: Mengambil dan menampilkan data siswa.
- Update: Memperbarui data siswa.
- Delete: Menghapus data siswa.

## Lisensi

Proyek ini dikembangkan untuk keperluan pembelajaran dan pengembangan aplikasi mobile.



<img width="1920" height="1032" alt="image" src="https://github.com/user-attachments/assets/d9a8e04a-57c3-4de7-a16a-1e5deef0abff" />
<img width="1920" height="1032" alt="image" src="https://github.com/user-attachments/assets/cb526619-0d07-41b6-84b4-abd46ed2a991" />

