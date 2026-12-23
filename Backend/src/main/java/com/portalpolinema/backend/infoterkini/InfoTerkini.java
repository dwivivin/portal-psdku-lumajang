package com.portalpolinema.backend.infoterkini;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "info_terkini")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InfoTerkini {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_info_terkini;

    // isi running text
    @Column(nullable = false, length = 300)
    private String teks;

    // tujuan saat diklik, boleh kosong. Contoh: "/berita" atau "https://..."
    @Column(length = 200)
    private String link;

    // nilai: "Aktif" (ditampilkan) atau "Nonaktif" (disembunyikan)
    @Column(nullable = false, length = 20)
    private String statusTampil;
}
