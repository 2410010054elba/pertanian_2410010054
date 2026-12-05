-- =====================================================
-- Database (MySQL / MariaDB)
-- Dibuat berdasarkan ERD yang diberikan
-- =====================================================
CREATE DATABASE IF NOT EXISTS pertanian_2410010054
  CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE pertanian_2410010054;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS tb_kelayakan, tb_siklus, tb_presentase, tb_presentasi,
  tb_penilaian_lahan, tb_solusi, tb_bukutamu, tb_komentar, tb_admin,
  tb_kategori_admin, tb_metode, tb_sektor1, tb_sektor2, tb_sektor3, tb_user;
SET FOREIGN_KEY_CHECKS = 1;

-- ---------- tb_user ----------
CREATE TABLE tb_user (
  id_user     INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nama_user   VARCHAR(150) NOT NULL,
  user_name   VARCHAR(100) NOT NULL,
  password    VARCHAR(255) NOT NULL,
  email       VARCHAR(150) NULL,
  PRIMARY KEY (id_user),
  UNIQUE KEY uq_user_username (user_name)
) ENGINE=InnoDB;

-- ---------- tb_kategori_admin ----------
CREATE TABLE tb_kategori_admin (
  id_kategori    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nama_kategori  VARCHAR(100) NOT NULL,
  hak_akses      VARCHAR(100) NULL,
  PRIMARY KEY (id_kategori)
) ENGINE=InnoDB;

-- ---------- tb_admin ----------
CREATE TABLE tb_admin (
  id_admin     INT UNSIGNED NOT NULL AUTO_INCREMENT,
  name_admin   VARCHAR(150) NOT NULL,
  kategori     INT UNSIGNED NULL,
  telepon      VARCHAR(20) NULL,
  username     VARCHAR(100) NOT NULL,
  password     VARCHAR(255) NOT NULL,
  level        VARCHAR(50) NULL,
  PRIMARY KEY (id_admin),
  UNIQUE KEY uq_admin_username (username),
  CONSTRAINT fk_admin_kategori FOREIGN KEY (kategori)
    REFERENCES tb_kategori_admin (id_kategori) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ---------- tb_metode ----------
CREATE TABLE tb_metode (
  id_metode    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nama_metode  VARCHAR(150) NOT NULL,
  PRIMARY KEY (id_metode)
) ENGINE=InnoDB;

-- ---------- tb_komentar ----------
CREATE TABLE tb_komentar (
  id_komentar    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_user        INT UNSIGNED NOT NULL,
  date_komentar  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  username       VARCHAR(100) NULL,
  email          VARCHAR(150) NULL,
  PRIMARY KEY (id_komentar),
  CONSTRAINT fk_komentar_user FOREIGN KEY (id_user)
    REFERENCES tb_user (id_user) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ---------- tb_bukutamu ----------
CREATE TABLE tb_bukutamu (
  id_bukutamu  INT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_user      INT UNSIGNED NOT NULL,
  nama_tamu    VARCHAR(150) NOT NULL,
  email        VARCHAR(150) NULL,
  perihal      TEXT NULL,
  PRIMARY KEY (id_bukutamu),
  CONSTRAINT fk_bukutamu_user FOREIGN KEY (id_user)
    REFERENCES tb_user (id_user) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ---------- tb_solusi ----------
CREATE TABLE tb_solusi (
  id_solusi        INT UNSIGNED NOT NULL AUTO_INCREMENT,
  kategori_solusi  VARCHAR(150) NULL,
  desc_solusi      TEXT NULL,
  tgl_upload       DATE NULL,
  PRIMARY KEY (id_solusi)
) ENGINE=InnoDB;

-- ---------- tb_sektor1 / tb_sektor2 / tb_sektor3 ----------
CREATE TABLE tb_sektor1 (
  id_sektor    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nama_sektor  VARCHAR(150) NOT NULL,
  desc_sektor  TEXT NULL,
  PRIMARY KEY (id_sektor)
) ENGINE=InnoDB;

CREATE TABLE tb_sektor2 (
  id_sektor    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nama_sektor  VARCHAR(150) NOT NULL,
  desc_sektor  TEXT NULL,
  PRIMARY KEY (id_sektor)
) ENGINE=InnoDB;

CREATE TABLE tb_sektor3 (
  id_sektor    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  nama_sektor  VARCHAR(150) NOT NULL,
  desc_sektor  TEXT NULL,
  PRIMARY KEY (id_sektor)
) ENGINE=InnoDB;

-- ---------- tb_penilaian_lahan ----------
CREATE TABLE tb_penilaian_lahan (
  id_penilaian      INT UNSIGNED NOT NULL AUTO_INCREMENT,
  tingkat_erosi     VARCHAR(100) NULL,
  kondisi_dreinase  VARCHAR(100) NULL,
  tekstur_tanah     VARCHAR(100) NULL,
  kondisi_basah     VARCHAR(100) NULL,
  kondisi_kering    VARCHAR(100) NULL,
  periode           DATE NULL,
  PRIMARY KEY (id_penilaian)
) ENGINE=InnoDB;

-- ---------- tb_presentasi ----------
CREATE TABLE tb_presentasi (
  id_presentasi    INT UNSIGNED NOT NULL AUTO_INCREMENT,
  bibit_tanaman    VARCHAR(150) NULL,
  siklus_pupuk     VARCHAR(150) NULL,
  presnet_cahaya   VARCHAR(150) NULL,
  siklus_pengairan VARCHAR(150) NULL,
  PRIMARY KEY (id_presentasi)
) ENGINE=InnoDB;

-- ---------- tb_kelayakan ----------
-- id_sektor merujuk ke salah satu tabel sektor (sektor1/2/3);
-- karena bentuk ERD tidak menyatukan sektor dalam satu tabel induk,
-- kolom ini disimpan tanpa FK tunggal (lihat catatan di bawah).
CREATE TABLE tb_kelayakan (
  id_kelayakan          INT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_sektor             INT UNSIGNED NULL,
  id_penilaian_lahan    INT UNSIGNED NULL,
  id_presentasi_lahan   INT UNSIGNED NULL,
  hasil_kelayakan       VARCHAR(150) NULL,
  PRIMARY KEY (id_kelayakan),
  CONSTRAINT fk_kelayakan_penilaian FOREIGN KEY (id_penilaian_lahan)
    REFERENCES tb_penilaian_lahan (id_penilaian) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT fk_kelayakan_presentasi FOREIGN KEY (id_presentasi_lahan)
    REFERENCES tb_presentasi (id_presentasi) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB;

-- ---------- tb_siklus ----------
CREATE TABLE tb_siklus (
  id_siklus  INT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_sektor  INT UNSIGNED NULL,
  periode    VARCHAR(100) NULL,
  desc_siklus VARCHAR(255) NULL,
  keterangan VARCHAR(255) NULL,
  PRIMARY KEY (id_siklus)
) ENGINE=InnoDB;

-- ---------- tb_presentase ----------
CREATE TABLE tb_presentase (
  id_presentase  INT UNSIGNED NOT NULL AUTO_INCREMENT,
  id_sektor      INT UNSIGNED NULL,
  desc_presentase TEXT NULL,
  PRIMARY KEY (id_presentase)
) ENGINE=InnoDB;


-- =====================================================
-- DATA AWAL AGROTRACK
-- =====================================================

INSERT INTO tb_metode (id_metode, nama_metode) VALUES
(1, 'Matching / Pencocokan Karakteristik Lahan'),
(2, 'Skoring Kelayakan Lahan'),
(3, 'Evaluasi Kesesuaian Tanaman'),
(4, 'Analisis Kondisi Tanah'),
(5, 'Penilaian Produktivitas Lahan');

INSERT INTO tb_sektor1 (id_sektor, nama_sektor, desc_sektor) VALUES
(1, 'Lahan Sawah', 'Lahan datar yang sesuai untuk tanaman padi dan tanaman pangan.'),
(2, 'Lahan Tegalan', 'Lahan kering yang sesuai untuk jagung, kedelai, dan palawija.'),
(3, 'Lahan Hortikultura', 'Lahan untuk sayuran, buah-buahan, dan tanaman hortikultura.'),
(4, 'Lahan Perkebunan', 'Lahan dengan tanaman tahunan seperti kelapa sawit dan karet.'),
(5, 'Lahan Campuran', 'Lahan yang dapat digunakan untuk beberapa jenis tanaman.' );

INSERT INTO tb_penilaian_lahan
(id_penilaian, tingkat_erosi, kondisi_dreinase, tekstur_tanah, kondisi_basah, kondisi_kering, periode) VALUES
(1, 'Rendah', 'Baik', 'Lempung berdebu', 'Tidak tergenang', 'Cukup lembap', '2026-01-15'),
(2, 'Sedang', 'Cukup', 'Lempung berpasir', 'Kadang tergenang', 'Kering sedang', '2026-02-10'),
(3, 'Rendah', 'Baik', 'Lempung', 'Tidak tergenang', 'Lembap', '2026-03-05'),
(4, 'Tinggi', 'Kurang', 'Pasir berlempung', 'Cepat kering', 'Sangat kering', '2026-04-12'),
(5, 'Sedang', 'Baik', 'Lempung liat', 'Cukup basah', 'Cukup kering', '2026-05-20');

-- Data pendukung untuk relasi tb_kelayakan.
INSERT INTO tb_presentasi
(id_presentasi, bibit_tanaman, siklus_pupuk, presnet_cahaya, siklus_pengairan) VALUES
(1, 'Padi varietas Ciherang', 'Setiap 2 minggu', 'Penuh', 'Setiap 5 hari'),
(2, 'Jagung hibrida', 'Setiap 3 minggu', 'Penuh', 'Setiap 7 hari'),
(3, 'Cabai merah', 'Setiap 2 minggu', 'Penuh', 'Setiap 3 hari'),
(4, 'Kacang tanah', 'Saat tanam dan berbunga', 'Penuh', 'Setiap 7 hari'),
(5, 'Tomat', 'Setiap 2 minggu', 'Penuh', 'Setiap 3 hari');

INSERT INTO tb_kelayakan
(id_kelayakan, id_sektor, id_penilaian_lahan, id_presentasi_lahan, hasil_kelayakan) VALUES
(1, 1, 1, 1, 'Sangat Layak untuk Padi'),
(2, 2, 2, 2, 'Layak dengan Perbaikan Drainase'),
(3, 3, 3, 3, 'Sangat Layak untuk Hortikultura'),
(4, 4, 4, 4, 'Tidak Layak tanpa Perbaikan Tanah'),
(5, 5, 5, 5, 'Layak Bersyarat');

ALTER TABLE tb_metode AUTO_INCREMENT = 6;
ALTER TABLE tb_sektor1 AUTO_INCREMENT = 6;
ALTER TABLE tb_penilaian_lahan AUTO_INCREMENT = 6;
ALTER TABLE tb_presentasi AUTO_INCREMENT = 6;
ALTER TABLE tb_kelayakan AUTO_INCREMENT = 6;
