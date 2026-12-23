-- Versi PostgreSQL dari insert_sample_berita.sql
-- Prasyarat: tabel users sudah berisi minimal 1 user (id_user = 1).
-- Disesuaikan dengan entity saat ini: kolom approval_request = nama_tabel, target_id, action, status, payload, id_user;
-- nilai enum mengikuti Java (Create/Approved, bukan CREATE/APPROVED).

INSERT INTO berita (judul, deskripsi, kategori, tanggal, file, slug, view) VALUES
('Pengumuman Penerimaan Mahasiswa Baru 2024', 'Polinema Lumajang dengan bangga mengumumkan pembukaan pendaftaran mahasiswa baru tahun akademik 2024/2025. Pendaftaran dapat dilakukan melalui portal PMB kami.', 'Akademik', '2024-04-15', '/uploads/berita/news-1.jpg', 'pengumuman-penerimaan-2024', 150),
('Beasiswa Penuh untuk Mahasiswa Berprestasi', 'Program beasiswa penuh tersedia untuk mahasiswa dengan prestasi akademik luar biasa. Daftar sekarang dan dapatkan kesempatan emas untuk melanjutkan studi tanpa beban biaya.', 'Akademik', '2024-04-10', '/uploads/berita/news-2.jpg', 'beasiswa-penuh-2024', 280),
('Festival Kampus 2024 Akan Digelar Bulan Mei', 'Acara tahunan Festival Kampus Polinema Lumajang akan diselenggarakan pada bulan Mei 2024. Berbagai kegiatan menarik, workshop, dan hiburan akan memeriahkan acara ini.', 'Kemahasiswaan', '2024-04-08', '/uploads/berita/news-3.jpg', 'festival-kampus-2024', 320),
('Kerjasama dengan Industri Teknologi Terkemuka', 'Polinema Lumajang menjalin kerjasama strategis dengan perusahaan teknologi terkemuka untuk program magang dan penempatan lulusan.', 'Umum', '2024-04-05', '/uploads/berita/news-4.jpg', 'kerjasama-industri-2024', 195),
('Peluncuran Laboratorium Komputer Generasi Terbaru', 'Polinema Lumajang telah meluncurkan laboratorium komputer dengan perangkat terbaru untuk mendukung pembelajaran praktik mahasiswa.', 'Akademik', '2024-04-01', '/uploads/berita/news-5.jpg', 'lab-komputer-terbaru', 250);

INSERT INTO approval_request (nama_tabel, target_id, action, status, payload, id_user)
SELECT 'berita', b.id_berita, 'Create', 'Approved',
       json_build_object('judul', b.judul, 'deskripsi', b.deskripsi, 'kategori', b.kategori,
                         'tanggal', b.tanggal, 'file', b.file, 'slug', b.slug, 'view', b.view)::text,
       1
FROM berita b
WHERE b.slug IN ('pengumuman-penerimaan-2024', 'beasiswa-penuh-2024', 'festival-kampus-2024', 'kerjasama-industri-2024', 'lab-komputer-terbaru');
