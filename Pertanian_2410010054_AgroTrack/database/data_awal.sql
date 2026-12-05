USE pertanian_2410010054;

SET FOREIGN_KEY_CHECKS = 0;
DELETE FROM tb_kelayakan;
DELETE FROM tb_presentasi;
DELETE FROM tb_penilaian_lahan;
DELETE FROM tb_sektor1;
DELETE FROM tb_metode;
SET FOREIGN_KEY_CHECKS = 1;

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
(5, 'Lahan Campuran', 'Lahan yang dapat digunakan untuk beberapa jenis tanaman.');

INSERT INTO tb_penilaian_lahan (id_penilaian, tingkat_erosi, kondisi_dreinase, tekstur_tanah, kondisi_basah, kondisi_kering, periode) VALUES
(1, 'Rendah', 'Baik', 'Lempung berdebu', 'Tidak tergenang', 'Cukup lembap', '2026-01-15'),
(2, 'Sedang', 'Cukup', 'Lempung berpasir', 'Kadang tergenang', 'Kering sedang', '2026-02-10'),
(3, 'Rendah', 'Baik', 'Lempung', 'Tidak tergenang', 'Lembap', '2026-03-05'),
(4, 'Tinggi', 'Kurang', 'Pasir berlempung', 'Cepat kering', 'Sangat kering', '2026-04-12'),
(5, 'Sedang', 'Baik', 'Lempung liat', 'Cukup basah', 'Cukup kering', '2026-05-20');

INSERT INTO tb_presentasi (id_presentasi, bibit_tanaman, siklus_pupuk, presnet_cahaya, siklus_pengairan) VALUES
(1, 'Padi varietas Ciherang', 'Setiap 2 minggu', 'Penuh', 'Setiap 5 hari'),
(2, 'Jagung hibrida', 'Setiap 3 minggu', 'Penuh', 'Setiap 7 hari'),
(3, 'Cabai merah', 'Setiap 2 minggu', 'Penuh', 'Setiap 3 hari'),
(4, 'Kacang tanah', 'Saat tanam dan berbunga', 'Penuh', 'Setiap 7 hari'),
(5, 'Tomat', 'Setiap 2 minggu', 'Penuh', 'Setiap 3 hari');

INSERT INTO tb_kelayakan (id_kelayakan, id_sektor, id_penilaian_lahan, id_presentasi_lahan, hasil_kelayakan) VALUES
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
