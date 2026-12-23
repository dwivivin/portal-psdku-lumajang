-- Jalankan SETELAH data diimpor dari MySQL (id ikut terbawa, tapi sequence PostgreSQL belum maju).
-- Tanpa ini, INSERT baru dari aplikasi akan gagal: duplicate key value violates unique constraint.
SELECT setval(pg_get_serial_sequence('program_studi','id'), COALESCE(MAX(id),0)+1, false) FROM program_studi;
SELECT setval(pg_get_serial_sequence('users','id_user'), COALESCE(MAX(id_user),0)+1, false) FROM users;
SELECT setval(pg_get_serial_sequence('kurikulum','id'), COALESCE(MAX(id),0)+1, false) FROM kurikulum;
SELECT setval(pg_get_serial_sequence('mata_kuliah','id'), COALESCE(MAX(id),0)+1, false) FROM mata_kuliah;
SELECT setval(pg_get_serial_sequence('dosen','id'), COALESCE(MAX(id),0)+1, false) FROM dosen;
SELECT setval(pg_get_serial_sequence('berita','id_berita'), COALESCE(MAX(id_berita),0)+1, false) FROM berita;
SELECT setval(pg_get_serial_sequence('pengumuman','id_pengumuman'), COALESCE(MAX(id_pengumuman),0)+1, false) FROM pengumuman;
SELECT setval(pg_get_serial_sequence('pmb','id_pmb'), COALESCE(MAX(id_pmb),0)+1, false) FROM pmb;
SELECT setval(pg_get_serial_sequence('preview_image','id_preview_image'), COALESCE(MAX(id_preview_image),0)+1, false) FROM preview_image;
SELECT setval(pg_get_serial_sequence('kalender_akademik','id_kalender_akademik'), COALESCE(MAX(id_kalender_akademik),0)+1, false) FROM kalender_akademik;
SELECT setval(pg_get_serial_sequence('jurnal','id'), COALESCE(MAX(id),0)+1, false) FROM jurnal;
SELECT setval(pg_get_serial_sequence('approval_request','id_approval_request'), COALESCE(MAX(id_approval_request),0)+1, false) FROM approval_request;
