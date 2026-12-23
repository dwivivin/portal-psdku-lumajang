package com.portalpolinema.backend.infoterkini;

import java.util.Comparator;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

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
public class InfoTerkiniService {
    private final ApprovalRequestRepository repo;
    private final InfoTerkiniRepository ir;
    private final PayloadParser payloadParser;
    private final UserRepository userRepo;

    // untuk navbar publik: hanya yang Aktif, yang terbaru di depan
    public List<InfoTerkini> getAllAktif() {
        return ir.findAll().stream()
                .filter(i -> "Aktif".equalsIgnoreCase(i.getStatusTampil()))
                .sorted(Comparator.comparingInt(InfoTerkini::getId_info_terkini).reversed())
                .toList();
    }

    // untuk halaman admin (daftar approval request milik user yang login)
    public List<ApprovalRequestList> getAllInfo(String search) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepo.findByEmail(email).orElseThrow();
        Integer idUser = currentUser.getId_user();

        return repo.findAll().stream()
                .filter(ar -> "info_terkini".equalsIgnoreCase(ar.getNama_tabel())
                        && idUser.equals(ar.getUser().getId_user()))
                .filter(ar -> matches(ar, search))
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

    private boolean matches(ApprovalRequest ar, String search) {
        if (search == null || search.isBlank()) return true;
        JsonNode p = payloadParser.parse(ar.getPayload(), ar.getId_approval_request());
        String q = search.toLowerCase();
        return p.path("teks").asText("").toLowerCase().contains(q)
                || p.path("link").asText("").toLowerCase().contains(q);
    }
}
