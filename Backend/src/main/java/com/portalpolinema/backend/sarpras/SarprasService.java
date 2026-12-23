package com.portalpolinema.backend.sarpras;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.databind.JsonNode;
import com.portalpolinema.backend.approvalRequest.ApprovalRequest;
import com.portalpolinema.backend.approvalRequest.ApprovalRequestRepository;
import com.portalpolinema.backend.approvalRequest.dto.ApprovalRequestList;
import com.portalpolinema.backend.shared.PayloadParser;
import com.portalpolinema.backend.user.User;
import com.portalpolinema.backend.user.UserRepository;
import com.portalpolinema.backend.user.dto.UserDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SarprasService {
    private final ApprovalRequestRepository repo;
    private final SarprasRepository sr;
    private final PayloadParser payloadParser;
    private final UserRepository userRepo;

    // untuk halaman publik
    public List<Sarpras> getAll() {
        return sr.findAll();
    }

    public Sarpras getBySlug(String slug) {
        return sr.findBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sarpras tidak ditemukan"));
    }

    // untuk halaman admin (daftar approval request milik user yang login)
    public List<ApprovalRequestList> getAllSarpras(String search, String category) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepo.findByEmail(email).orElseThrow();
        Integer idUser = currentUser.getId_user();

        return repo.findAll().stream()
                .filter(ar -> "sarpras".equalsIgnoreCase(ar.getNama_tabel())
                        && idUser.equals(ar.getUser().getId_user()))
                .filter(ar -> matches(ar, search, category))
                .map(ar -> new ApprovalRequestList(
                        ar.getId_approval_request(),
                        ar.getNama_tabel(),
                        ar.getTargetId(),
                        ar.getAction().name(),
                        ar.getStatus().name(),
                        payloadParser.parse(ar.getPayload(), ar.getId_approval_request()),
                        new UserDto(ar.getUser().getId_user(), ar.getUser().getNama())))
                .toList();
    }

    private boolean matches(ApprovalRequest ar, String search, String category) {
        JsonNode p = payloadParser.parse(ar.getPayload(), ar.getId_approval_request());
        String judul = p.path("judul").asText("").toLowerCase();
        String deskripsi = p.path("deskripsi").asText("").toLowerCase();
        String kategori = p.path("kategori").asText("").toLowerCase();

        boolean matchKategori = category == null || category.isBlank() || kategori.equals(category.toLowerCase());
        boolean matchSearch = true;
        if (search != null && !search.isBlank()) {
            String q = search.toLowerCase();
            matchSearch = judul.contains(q) || deskripsi.contains(q);
        }
        return matchKategori && matchSearch;
    }
}
