# Jasa2410010132

Aplikasi desktop **Java Swing** untuk mengelola data jasa (toko, cabang, layanan, promo, user, dan transaksi) dengan database **MySQL (XAMPP)**. Setiap tabel punya satu halaman CRUD (Create, Read, Update, Delete).

- **NIM:** 2410010132
- **Nama:** Muhammad Arsyad Sya'bani
- **Database:** `jasa_2410010132`

---

## Teknologi

| Komponen | Keterangan |
|---|---|
| Bahasa | Java (JDK 25) |
| IDE | Apache NetBeans |
| GUI | Java Swing (JFrame Form, GroupLayout) |
| Database | MySQL / MariaDB via XAMPP |
| Driver | `mysql-connector-java-5.1.23-bin.jar` |

---

## Struktur Project

```
Jasa2410010132
└── Source Packages
    ├── crud
    │   └── crud.java                  → semua perintah database
    ├── frame
    │   ├── frameutama.java / .form    → halaman utama (menu)
    │   ├── framestore.java / .form    → CRUD tabel store
    │   ├── framebranch.java / .form   → CRUD tabel branch
    │   ├── frameservice.java / .form  → CRUD tabel service
    │   ├── framepromo.java / .form    → CRUD tabel promo
    │   ├── frameuser.java / .form     → CRUD tabel user
    │   └── frametransaction.java / .form → CRUD tabel transaction
    └── jasa2410010132
        └── jasa2410010132.java        → class main (pintu masuk program)
```

---

## Struktur Database

Database `jasa_2410010132` terdiri dari 6 tabel.

| Tabel | Fungsi | Kolom utama |
|---|---|---|
| `store` | Data toko | id_store, name, address, latitude, longitude, file_name, mime, original_filename |
| `branch` | Cabang milik toko | id_branch, name, address, latitude, longitude, id_store |
| `service` | Layanan yang ditawarkan toko | id_service, name, minimum_price, id_store |
| `promo` | Promo milik toko | id_promo, name, start_date, end_date, promo_details, id_store |
| `user` | Akun pengguna | id_user, name, email, password, role |
| `transaction` | Pesanan layanan oleh user | id_trans, id_user, id_store, id_service, name, phone, file_name, file_path, file_size, message, delivery_type, delivery_address, trans_date, price, status |

### Relasi antar tabel (Foreign Key)

```
store ──< branch        (hapus store → branch ikut terhapus)
store ──< service       (hapus store → service ikut terhapus)
store ──< promo         (hapus store → promo ikut terhapus)
user, store, service ──< transaction
```

- `branch`, `service`, dan `promo` bergantung pada `store` lewat `id_store`.
- `transaction` bergantung pada `user`, `store`, dan `service`.
- Kolom `file_name`, `mime`, `original_filename` di tabel `store` menyimpan info file gambar toko (nama file tersimpan, jenis file, dan nama asli saat diunggah). Kolom ini opsional.

---

## Cara Menjalankan

1. **Nyalakan XAMPP**, aktifkan **Apache** dan **MySQL**.
2. Buka `http://localhost/phpmyadmin`, buat database `jasa_2410010132`, lalu **Import** file `jasa_2410010132.sql`.
3. Buka project di **NetBeans**. Pastikan library `mysql-connector-java-5.1.23-bin.jar` ada di folder **Libraries**.
4. Klik kanan project → **Clean and Build**.
5. Jalankan `jasa2410010132.java` (klik kanan → **Run File**).

Pengaturan koneksi ada di `crud/crud.java`:

```java
private String username = "root";
private String password = "";
private String urlDatabase = "jdbc:mysql://localhost:3306/jasa_2410010132";
```

Ubah nilainya jika XAMPP kamu memakai password atau port yang berbeda.

---

## Cara Memakai Aplikasi

1. Program terbuka di **Halaman Utama** dengan 6 tombol. Klik salah satu untuk membuka halaman tabelnya.
2. **Tambah data:** isi semua field, lalu klik **SIMPAN**. Jika ID sudah ada, muncul pesan "data yang dimasukan sudah ada" dan field terisi dengan data lama.
3. **Ubah data:** klik baris di tabel (atau ketik ID), edit field, lalu klik **UBAH**.
4. **Hapus data:** klik baris di tabel (atau ketik ID), lalu klik **HAPUS**.
5. **Cari cepat:** ketik ID di field paling atas, field lain terisi otomatis kalau datanya ditemukan.

### Urutan pengisian data (karena foreign key)

1. `store`
2. `branch`, `service`, `promo`, dan `user`
3. `transaction` paling akhir

Mengisi `transaction` sebelum `store`, `user`, dan `service` ada akan menampilkan pesan error foreign key.

### Format input khusus

| Field | Format | Contoh |
|---|---|---|
| Promo: Start Date, End Date | `yyyy-MM-dd` | `2026-12-01` |
| Transaction: Trans Date | `yyyy-MM-dd HH:mm:ss` (boleh kosong, otomatis waktu sekarang) | `2026-12-05 10:30:00` |
| Service: Harga Minimum, Transaction: Price | angka | `25000` |

---

## Penjelasan Kode

### `crud/crud.java`
Class yang mengurus koneksi dan semua perintah SQL. Tiap tabel punya tiga method:

| Method | Fungsi |
|---|---|
| `simpanX(...)` | Cek ID dulu. Jika belum ada, jalankan `INSERT`. Jika sudah ada, kirim data lama ke frame |
| `ubahX(...)` | Jalankan `UPDATE` berdasarkan ID |
| `hapusX(id)` | Jalankan `DELETE` berdasarkan ID |

(`X` diganti nama tabel, misalnya `simpanStore`, `ubahBranch`, `hapusPromo`.)

Semua query memakai `PreparedStatement` agar aman dari SQL injection. Variabel `DUBLIKASIDATA` menandai apakah data yang dimasukkan sudah ada.

### `frame/frameX.java`
Tiap frame punya bagian yang sama:

| Bagian | Fungsi |
|---|---|
| `tampilDataX()` | Mengambil semua data tabel dan menampilkannya di JTable |
| `bersihkanForm()` | Mengosongkan semua field setelah hapus |
| `BtnSimpanActionPerformed` | Validasi field wajib, lalu memanggil `simpanX` |
| `BtnUbahActionPerformed` | Memanggil `ubahX` |
| `BtnHapusActionPerformed` | Memanggil `hapusX` |
| `Txt...KeyReleased` | Mencari data berdasarkan ID yang diketik |
| `Table...MouseClicked` | Mengisi form dari baris tabel yang diklik |

### `frame/frameutama.java`
Menu utama. Tiap tombol membuka frame tabel yang sesuai dengan `new frameX().setVisible(true)`.

### File `.form`
File desain NetBeans. Dengan file ini, tampilan frame bisa diedit lewat tab **Design**. Kode di blok `Generated Code` dibuat otomatis, jadi jangan diedit manual.

---

## Alur Kerja Program

```
Main → frameutama → klik tombol → frameX
                                   │
                  ┌────────────────┼────────────────┐
               SIMPAN            UBAH             HAPUS
                  └────────────────┼────────────────┘
                                 crud.java
                                   │
                          MySQL (jasa_2410010132)
                                   │
                         tampilDataX() → JTable
```

---

## Masalah Umum

| Masalah | Penyebab dan solusi |
|---|---|
| `Communications link failure` | MySQL XAMPP belum menyala |
| `Unknown database 'jasa_2410010132'` | Database belum dibuat atau belum diimpor |
| `Access denied for user 'root'` | Password di `crud.java` tidak sesuai |
| `ClassNotFoundException: com.mysql.jdbc.Driver` | Library connector belum ditambahkan ke Libraries |
| `Cannot add or update a child row` | Data induk belum ada. Isi `store`, `user`, atau `service` dulu |
| Tabel kosong saat dibuka | Belum ada data. Tambahkan lewat tombol SIMPAN |
