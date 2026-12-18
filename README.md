# QuestFirebase

Aplikasi Manajemen Data Siswa berbasis Android yang dikembangkan menggunakan **Kotlin**, **Jetpack Compose**, **MVVM Architecture**, **Navigation Compose**, dan **Firebase Cloud Firestore**.

---

## 📌 Identitas Proyek
* **Nama Proyek:** QuestFirebase
* **Package Name:** `com.fana06.questfirebase`
* **Application ID:** `com.fana06.questfirebase`
* **Database:** Firebase Cloud Firestore
* **UI Framework:** Jetpack Compose (Material 3)
* **Arsitektur:** MVVM (Model-View-ViewModel) dengan Repository Pattern & Dependency Injection (ContainerApp)

---

## 🚀 Fitur Utama
1. **Daftar Siswa (Home):** Menampilkan seluruh data siswa yang tersimpan di Cloud Firestore. Menampilkan pesan *Empty State* ketika data kosong.
2. **Tambah Data Siswa (Entry):** Form penambahan siswa baru dengan validasi input (nama, alamat, nomor telepon).
3. **Detail Siswa:** Menampilkan informasi detail siswa berdasarkan `idSiswa` menggunakan `SavedStateHandle`.
4. **Edit Data Siswa:** Memperbarui data siswa di Firestore dengan mengisi form otomatis dari data sebelumnya.
5. **Hapus Data Siswa:** Menghapus data siswa dari Firestore dengan dialog konfirmasi (`AlertDialog`).
6. **Penanganan Status (UI State):** Loading, Success, dan Error Handling pada setiap halaman.

---

## 🛠️ Arsitektur & Struktur Proyek

```text
com.fana06.questfirebase/
├── MainActivity.kt
├── modeldata/
│   └── Siswa.kt
├── repositori/
│   ├── ContainerApp.kt
│   └── RepositorySiswa.kt
├── view/
│   ├── HalamanHome.kt
│   ├── HalamanEntry.kt
│   ├── HalamanDetail.kt
│   ├── HalamanEdit.kt
│   ├── SiswaTopAppBar.kt
│   ├── route/
│   │   ├── DestinasiNavigasi.kt
│   │   ├── DestinasiHome.kt
│   │   ├── DestinasiEntry.kt
│   │   ├── DestinasiDetail.kt
│   │   └── DestinasiEdit.kt
│   └── controlNavigasi/
│       └── PetaNavigasi.kt
└── viewmodel/
    ├── HomeViewModel.kt
    ├── EntryViewModel.kt
    ├── DetailViewModel.kt
    ├── EditViewModel.kt
    └── PenyediaViewModel.kt
```

---

## 📸 Tangkapan Layar (Screenshots)

### 1. Home (Data Kosong)
![Home Data Kosong](docs/screenshots/01_home_empty.png)

### 2. Form Tambah Siswa
![Form Tambah Siswa](docs/screenshots/02_form_tambah.png)

### 3. Home (2 Data)
![Home Multi Data](docs/screenshots/03_home_multi_data.png)

### 4. Detail Siswa
![Detail Siswa](docs/screenshots/04_detail_siswa.png)

### 5. Form Edit Siswa
![Form Edit Siswa](docs/screenshots/05_form_edit.png)

### 6. Konfirmasi Hapus
![Konfirmasi Hapus](docs/screenshots/06_konfirmasi_hapus.png)

### 7. Home (Data Setelah Dihapus)
![Home Setelah Dihapus](docs/screenshots/07_home_after_delete.png)

### 8. Bukti Data Masuk ke Firebase
![Firestore Console Input](docs/screenshots/08_firebase_console_add.png)

### 9. Bukti Data Terhapus dari Firebase
![Firestore Console Delete](docs/screenshots/09_firebase_console_delete.png)

---

## ⚙️ Persyaratan Gradle & Dependencies
* **Gradle Wrapper:** 9.6.0
* **AGP:** 8.7.3
* **Kotlin:** 2.0.21
* **Compose BOM:** 2024.12.01
* **Firebase BOM:** 33.7.0
* Dependency dikelola terpusat melalui `gradle/libs.versions.toml` (Version Catalog).
