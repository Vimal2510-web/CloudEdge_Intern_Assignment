package com.example.GitHub_Access_Report.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.GitHub_Access_Report.DTO.AccessReportDTO;
import com.example.GitHub_Access_Report.Service.AccessReportService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/github")
public class AccessReportController {

    private final AccessReportService accessReportService;

    public AccessReportController(AccessReportService accessReportService) {
        this.accessReportService = accessReportService;
    }

    @GetMapping("/access-report")
    public Mono<List<AccessReportDTO>> getAccessReport() {
        return accessReportService.generateAccessReport();
    }
}

