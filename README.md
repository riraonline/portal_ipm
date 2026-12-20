# 📱 Portal IPM — Aplikasi Manajemen & Informasi Organisasi

![Platform](https://img.shields.io/badge/Platform-Android-009B4D?style=for-the-badge&logo=android&logoColor=white) ![Language](https://img.shields.io/badge/Language-Java-FFE000?style=for-the-badge&logo=openjdk&logoColor=111111) ![UI Style](https://img.shields.io/badge/UI%20Style-Neo%20Brutalism-DC2626?style=for-the-badge) ![Status](https://img.shields.io/badge/Project-UTS%20IF702%20UNSIA-111111?style=for-the-badge)

**Portal IPM** adalah aplikasi mobile Android berbasis **Java & XML** dengan studi kasus **Ikatan Pelajar Muhammadiyah (IPM)** untuk memenuhi tugas **Ujian Tengah Semester (UTS) Mata Kuliah Pemrograman Bergerak (IF702) — Universitas Siber Asia**.

Aplikasi ini mengusung gaya visual **Neo Brutalisme** dengan border hitam tegas (`3dp`), bayangan offset keras tanpa blur, sudut kotak tajam, serta palet warna dari logo resmi IPM (**Kuning `#FFE000`**, **Hijau `#009B4D`**, **Merah `#DC2626`**, **Hitam `#111111`**, dan latar **Krem `#FFFDF5`**).

---

## 📑 Daftar Isi

* [✨ Fitur Utama](#-fitur-utama)
* [🔄 Alur Penggunaan Aplikasi](#-alur-penggunaan-aplikasi)
* [🔑 Data Akun untuk Login](#-data-akun-untuk-login)
* [📸 Tampilan & Penjelasan Screenshot](#-tampilan--penjelasan-screenshot)
* [🛠️ Struktur Proyek & Lokasi Screenshot](#-struktur-proyek--lokasi-screenshot)
* [🚀 Cara Menjalankan Proyek](#-cara-menjalankan-proyek)
* [👤 Identitas Pengembang](#-identitas-pengembang)

---

## ✨ Fitur Utama

1. **SplashScreen (3 Detik)**

   * Menampilkan logo resmi IPM, judul aplikasi, semboyan *"Nuun wal Qalami wa maa Yasthuruun"*, strip tri-warna IPM, serta animasi indikator loading kotak Neo Brutalisme.
   * Berpindah otomatis ke halaman **Login** tepat setelah **3 detik**.

2. **Halaman Login & Register**

   * **3 Inputan Login:** `Username`, `Password` (dilengkapi tombol *toggle show/hide*), dan `Status` menggunakan `Spinner` dengan 2 pilihan (**Admin** dan **User**).
   * **Tombol Reset:** Membersihkan seluruh kolom input secara cepat.
   * **Navigasi Dua Arah:** Tautan **Buat di sini** untuk menuju halaman `Register` dan **Masuk di sini** untuk kembali ke halaman `Login`.
   * **Halaman Register:** Sesuai ketentuan tugas, tombol `Register` sengaja **tidak melakukan aksi apa pun** saat diklik.

3. **Dashboard Berbasis Hak Akses (Role-Based)**

   * Menampilkan **nama lengkap pengguna** dan **status login** (`Admin` / `User`).
   * **Akses Admin (`AKSES PENUH`):** Dapat mengakses 6 fitur pengelolaan di Beranda (`Kelola Kader`, `Data Ranting`, `Laporan Proker`, `Pengumuman`, `Pengaturan`, `Bantuan`) serta tombol **`+ TAMBAH AGENDA BARU`** dan opsi *Edit* pada tab Agenda.
   * **Akses User (`AKSES TERBATAS`):** Hanya dapat mengakses 3 fitur umum (`Agenda`, `Pengumuman`, `Profil Saya`), dilengkapi kartu terkunci (*dashed border*), banner **`FITUR LAINNYA DIBATASI`**, dan *Mode Lihat Saja* pada tab Agenda.

4. **3 Menu Bottom Navigation (Fragment)**

   * **Beranda (`BerandaFragment`):** Ringkasan sambutan, status login, informasi hak akses, dan grid fitur dinamis.
   * **Agenda (`AgendaFragment`):** Daftar program kerja autentik IPM per bidang (**Perkaderan**, **KDI**, **PIP**, **ASBO**) lengkap dengan pop-up detail kegiatan.
   * **Profil (`ProfilFragment`):** Kartu Tanda Anggota (**KTA Digital IPM**), rincian hak akses akun, dan profil singkat organisasi.

5. **Tombol Logout**

   * Dilengkapi dialog konfirmasi keluar dan menggunakan flag `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK` agar pengguna tidak dapat kembali ke Dashboard lewat tombol *Back*.

---

## 🔄 Alur Penggunaan Aplikasi

```text
[ SplashActivity (3 Detik) ]
            │
            ▼
     [ LoginActivity ] ◄──────────┐
       │           │              │
       │           └─► [ RegisterActivity ]
       │                 (Tombol Register: No Action)
       │
       ▼ (Validasi Username + Password + Status Spinner)
[ DashboardActivity ]
       ├── Tombol LOGOUT ──► Konfirmasi ──► Kembali ke LoginActivity
       │
       └── Bottom Navigation (3 Fragment):
             ├── 1. BerandaFragment  (Grid Admin: 6 Fitur | User: 3 Fitur + Terkunci)
             ├── 2. AgendaFragment   (Daftar Proker IPM | Admin: Bisa Tambah/Edit)
             └── 3. ProfilFragment   (KTA Digital IPM, Hak Akses, Tentang IPM)
```

---

## 🔑 Data Akun untuk Login

Gunakan kredensial berikut untuk menguji perbedaan hak akses antara **Admin** dan **User**:

| Role / Status | Username | Password | Pilihan Spinner | Nama Tampil | Hak Akses |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Admin** | `adminipm` | `admin123` | `Admin` | Richardin Rafsanjani | **Akses Penuh** (Semua fitur terbuka + tambah/edit agenda) |
| **User** | `kaderipm` | `kader123` | `User` | Kader IPM | **Akses Terbatas** (Hanya fitur umum & lihat saja) |

> **Catatan:** Sistem memvalidasi kecocokan **username, password, dan status spinner** secara bersamaan. Jika username benar tetapi status yang dipilih tidak sesuai, login akan ditolak dengan pesan peringatan (*Toast*).

---

## 📸 Tampilan & Penjelasan Screenshot

### 1. SplashScreen & Autentikasi

| SplashScreen | Halaman Login | Halaman Register |
| :---: | :---: | :---: |
| <img src="screenshots/01_splash.png" width="220" alt="SplashScreen" /> | <img src="screenshots/02_login.png" width="220" alt="Login" /> | <img src="screenshots/03_register.png" width="220" alt="Register" /> |
| Layar pembuka selama 3 detik menampilkan **Logo IPM**, identitas aplikasi, dan indikator kotak loading. | Form masuk dengan input **Username**, **Password** (*toggle mata*), **Spinner Status**, tombol **Login** & **Reset**. | Tampilan pendaftaran akun baru dengan tautan kembali ke Login; tombol **Register** tidak menjalankan aksi. |

### 2. Dashboard — Mode Admin (`AKSES PENUH`)

| Tab Beranda (Admin) | Tab Agenda (Admin) | Tab Profil (Admin) |
| :---: | :---: | :---: |
| <img src="screenshots/04_admin_beranda.png" width="220" alt="Admin Beranda" /> | <img src="screenshots/05_admin_agenda.png" width="220" alt="Admin Agenda" /> | <img src="screenshots/06_admin_profil.png" width="220" alt="Admin Profil" /> |
| Menampilkan nama pengguna, badge hijau **`AKSES PENUH`**, informasi akses, dan **6 fitur aktif** pengelolaan organisasi. | Menampilkan tombol kuning **`+ TAMBAH AGENDA BARU (ADMIN)`** serta daftar 5 program kerja IPM yang dapat diedit. | Menampilkan **KTA Digital IPM** dengan badge **`ADMIN`**, daftar seluruh hak akses penuh, dan info singkat organisasi IPM. |

### 3. Dashboard — Mode User (`AKSES TERBATAS`)

| Tab Beranda (User) | Tab Agenda (User) | Tab Profil (User) |
| :---: | :---: | :---: |
| <img src="screenshots/07_user_beranda.png" width="220" alt="User Beranda" /> | <img src="screenshots/08_user_agenda.png" width="220" alt="User Agenda" /> | <img src="screenshots/09_user_profil.png" width="220" alt="User Profil" /> |
| Menampilkan badge kuning **`AKSES TERBATAS`**, **3 fitur aktif**, 1 kartu terkunci, dan banner **`FITUR LAINNYA DIBATASI`**. | Tombol tambah agenda disembunyikan dan diganti banner **`Mode Lihat Saja`**. Detail kegiatan tetap dapat dibaca. | Menampilkan **KTA Digital IPM** dengan badge merah **`USER`** serta ringkasan batasan hak akses anggota biasa. |

---

## 🛠️ Struktur Proyek & Lokasi Screenshot

Simpan seluruh file gambar screenshot di dalam folder **`screenshots/`** yang berada sejajar dengan folder `app/` dan file `README.md`:

```text
PortalIPM/
├── README.md
├── screenshots/                # <-- Taruh 9 file screenshot di sini
│   ├── 01_splash.png
│   ├── 02_login.png
│   ├── 03_register.png
│   ├── 04_admin_beranda.png
│   ├── 05_admin_agenda.png
│   ├── 06_admin_profil.png
│   ├── 07_user_beranda.png
│   ├── 08_user_agenda.png
│   └── 09_user_profil.png
└── app/src/main/
    ├── AndroidManifest.xml
    ├── java/com/example/portalipm/
    │   ├── SplashActivity.java
    │   ├── LoginActivity.java
    │   ├── RegisterActivity.java
    │   ├── DashboardActivity.java
    │   ├── BerandaFragment.java
    │   ├── AgendaFragment.java
    │   └── ProfilFragment.java
    └── res/
        ├── color/nb_nav_selector.xml
        ├── drawable/           # logo_ipm.png, ikon vektor & XML Neo Brutalisme
        ├── layout/             # Layout Activity, Fragment & item Spinner
        ├── menu/bottom_nav_menu.xml
        └── values/             # colors.xml, strings.xml, themes.xml
```

---

## 🚀 Cara Menjalankan Proyek

1. **Clone atau Unduh Repository**

   ```bash
   git clone https://github.com/USERNAME_KAMU/PortalIPM.git
   ```
2. Buka **Android Studio**, pilih **Open**, lalu arahkan ke folder `PortalIPM`.
3. Tunggu proses **Gradle Sync** hingga selesai.
4. Pastikan file logo IPM tersedia di `app/src/main/res/drawable/logo_ipm.png`.
5. Pilih **Emulator** atau perangkat Android fisik (minimal Android 7.0 / API 24).
6. Klik tombol **Run ▶** untuk membangun dan menjalankan aplikasi.

---

## 👤 Identitas Pengembang

* **Nama:** Richardin Rafsanjani
* **Program Studi:** PJJ Informatika — Universitas Siber Asia
* **Mata Kuliah:** Pemrograman Bergerak (IF702)
* **Dosen Pengampu:** Andi Asvin Mahersatillah Suradi, S.Kom., M.T.
* **Tahun Ajaran:** Semester Ganjil 2026/2027