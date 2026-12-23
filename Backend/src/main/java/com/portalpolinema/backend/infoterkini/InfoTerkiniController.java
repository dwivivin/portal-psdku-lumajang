package com.portalpolinema.backend.infoterkini;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.portalpolinema.backend.approvalRequest.dto.ApprovalRequestList;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/info-terkini")
@RequiredArgsConstructor
public class InfoTerkiniController {

    private final InfoTerkiniService is;

    @GetMapping
    public List<InfoTerkini> getAllAktif() {
        return is.getAllAktif();
    }

    @GetMapping("/approvalRequest")
    public List<ApprovalRequestList> getAllInfo(@RequestParam(required = false) String search) {
        return is.getAllInfo(search);
    }
}
