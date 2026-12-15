# Sistem Manajemen Pegawai Toko

Program sederhana berbasis Java untuk mengelola dan menampilkan informasi pegawai toko. Program ini dibuat sebagai implementasi konsep Pemrograman Berorientasi Objek (OOP).

## Teknologi

- Java
- GNU Make

## Struktur Project

```text
.
├── src/
│   ├── Main.java
│   ├── Pegawai.java
│   ├── PegawaiTetap.java
│   └── PegawaiHarian.java
├── .gitignore
└── Makefile
```

## Menjalankan Program

Pastikan Java JDK dan GNU Make sudah terpasang.

Jalankan perintah berikut dari direktori utama project:

```bash
make run
```

Perintah tersebut akan:
1. Mengompilasi seluruh file Java ke direktori `dist`.
2. Menjalankan program melalui class `Main`.

## Fitur

- Menampilkan informasi pegawai.
- Membedakan pegawai tetap dan pegawai harian.
- Menghitung gaji berdasarkan jenis pegawai.

## Konsep OOP yang Digunakan

| Konsep | Implementasi |
|---|---|
| Abstract Class | `Pegawai` |
| Encapsulation | Atribut `private` dan getter/setter |
| Constructor | Inisialisasi atribut setiap class |
| Inheritance | `PegawaiTetap` dan `PegawaiHarian` mewarisi `Pegawai` |
| Abstract Method | `getStatus()` dan `hitungGaji()` |
| Method Overriding | Implementasi method abstract pada subclass |
| Polymorphism | Array bertipe `Pegawai` menampung objek dari kedua subclass |

## Perhitungan Gaji

- **Pegawai Tetap:** Gaji berdasarkan gaji bulanan.
- **Pegawai Harian:** Gaji dihitung berdasarkan jumlah jam kerja dikalikan upah per jam.

## Data Contoh

Program menggunakan dua data pegawai:

| Nama | ID Pegawai | Posisi | Status |
|---|---|---|---|
| Majid | 12345 | Kasir | Pegawai Tetap |
| Asep | 123123 | OB | Pegawai Harian |

Data tersebut merupakan data contoh yang didefinisikan langsung di `Main.java`.
