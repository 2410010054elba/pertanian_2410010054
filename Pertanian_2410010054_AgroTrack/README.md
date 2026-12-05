# AgroTrack — Sistem Penilaian Kelayakan Lahan

Project Java Swing NPM/NIM `2410010054`.

Aplikasi memakai satu frame utama dengan combo box untuk memilih tabel, form input di sebelah kiri, tabel data di sebelah kanan, dan tombol CRUD.

## Tabel CRUD
Tabel admin dan user tidak dihitung. Tabel yang tersedia:

- `tb_metode`
- `tb_sektor1`
- `tb_penilaian_lahan`
- `tb_kelayakan`

## Data awal
File `database/pertanian_2410010054.sql` sudah berisi data contoh untuk empat tabel utama dan data pendukung `tb_presentasi`.

Jika struktur database sudah ada dan hanya ingin mengisi ulang data, gunakan file `database/data_awal.sql`.

## Menjalankan
1. Jalankan Apache dan MySQL dari XAMPP.
2. Import `database/pertanian_2410010054.sql` melalui phpMyAdmin.
3. Buka project di NetBeans lalu jalankan.
4. Koneksi default: `localhost:3306`, user `root`, password kosong.

Entry point: `pertanian_2410010054.Pertanian_2410010054`.
