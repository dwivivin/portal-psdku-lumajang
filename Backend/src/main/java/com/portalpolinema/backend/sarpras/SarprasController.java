package com.portalpolinema.backend.sarpras;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.portalpolinema.backend.approvalRequest.dto.ApprovalRequestList;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sarpras")
@RequiredArgsConstructor
public class SarprasController {

    private final SarprasService ss;

    @GetMapping
    public List<Sarpras> getAll() {
        return ss.getAll();
    }

    @GetMapping("/slug/{slug}")
    public Sarpras getBySlug(@PathVariable String slug) {
        return ss.getBySlug(slug);
    }

    @GetMapping("/approvalRequest")
    public List<ApprovalRequestList> getAllSarpras(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category) {
        return ss.getAllSarpras(search, category);
    }
}
