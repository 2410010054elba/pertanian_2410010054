AgroTrack — Sistem Penilaian Kelayakan Lahan
AgroTrack adalah aplikasi desktop berbasis Java Swing untuk mengelola data yang berkaitan dengan penilaian kelayakan lahan pertanian. Aplikasi ini menyediakan form dan tabel data dengan operasi CRUD (tambah, lihat, ubah, dan hapus), serta menggunakan MySQL sebagai penyimpanan data.

 Lokasi proyek aplikasi: Pertanian_2410010054_AgroTrack/ 

Fitur
Aplikasi menyediakan pengelolaan data untuk empat tabel berikut:

	•	Metode (tb_metode)
	•	Sektor 1 (tb_sektor1)
	•	Penilaian Lahan (tb_penilaian_lahan)
	•	Kelayakan (tb_kelayakan)

Data ditampilkan dalam tabel. Pilih baris untuk memuat data ke formulir, lalu gunakan tombol Simpan, Ubah, atau Hapus sesuai kebutuhan.

Teknologi
	•	Java 21
	•	Java Swing
	•	MySQL atau MariaDB
	•	MySQL Connector/J 8.4.0 (tersedia di folder lib/)
	•	Apache NetBeans dengan proyek Ant

Persiapan
Pastikan perangkat Anda memiliki:

	1.	Java Development Kit (JDK) 21.
	2.	Apache NetBeans yang mendukung proyek Java berbasis Ant.
	3.	MySQL atau MariaDB yang berjalan secara lokal. XAMPP dapat digunakan untuk menjalankan Apache dan MySQL; Apache hanya diperlukan jika Anda ingin memakai phpMyAdmin.

Menyiapkan database
	1.	Jalankan layanan MySQL/MariaDB.
	2.	Buka phpMyAdmin atau klien database lain.
	3.	Impor file Pertanian_2410010054_AgroTrack/database/pertanian_2410010054.sql.
	4.	Pastikan database pertanian_2410010054 berhasil dibuat.

Peringatan: skrip pertanian_2410010054.sql berisi perintah DROP TABLE IF EXISTS untuk tabel-tabel proyek sebelum membuat ulang skema. Jika database tersebut sudah berisi data yang ingin dipertahankan, buat cadangan terlebih dahulu sebelum mengimpor skrip.

File Pertanian_2410010054_AgroTrack/database/data_awal.sql hanya untuk mengisi ulang data contoh setelah struktur database tersedia. Skrip ini mengosongkan data pada tabel terkait sebelum memasukkan data contoh baru.

Menjalankan aplikasi
	1.	Buka NetBeans.
	2.	Pilih File → Open Project, lalu buka folder Pertanian_2410010054_AgroTrack.
	3.	Pastikan layanan database aktif dan database sudah disiapkan.
	4.	Jalankan proyek menggunakan Run Project.

Kelas utama aplikasi adalah pertanian_2410010054.Pertanian_2410010054.

Konfigurasi koneksi database
Konfigurasi koneksi berada di Pertanian_2410010054_AgroTrack/src/crud/crud.java. Nilai bawaan proyek adalah:

	•	Host: localhost
	•	Port: 3306
	•	Database: pertanian_2410010054
	•	Username: root
	•	Password: kosong

Jika konfigurasi MySQL Anda berbeda, ubah URL, username, dan password di kelas crud sebelum menjalankan aplikasi.

Struktur folder

 .
├── README.md
└── Pertanian_2410010054_AgroTrack/
    ├── database/       # Skrip skema dan data contoh
    ├── dokumen_asli/   # ERD dan dokumen pendukung
    ├── lib/            # MySQL Connector/J
    ├── src/            # Source code Java
    ├── build.xml       # Konfigurasi build Ant
    └── dist/           # JAR hasil build yang disertakan
 
