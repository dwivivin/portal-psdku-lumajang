package com.portalpolinema.backend.sarpras;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sarpras")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sarpras {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_sarpras;

    @Column(nullable = false, length = 100, unique = true)
    private String judul;

    @Column(nullable = false, length = 100, unique = true)
    private String slug;

    // nilai: "akademik" atau "non-akademik"
    @Column(nullable = false, length = 30)
    private String kategori;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String deskripsi;

    @Column(length = 150)
    private String lokasi;

    // nilai: "Aktif" atau "Nonaktif"
    @Column(nullable = false, length = 20)
    private String statusFasilitas;

    // daftar fasilitas, satu item per baris
    @Column(columnDefinition = "TEXT")
    private String fasilitas;

    @Column(nullable = false, length = 150)
    private String file;
}
