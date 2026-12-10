package com.aegirxcare.aegirxcarequalite.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/qualite")
public class QualiteController {

    public record QualiteStatusResponse(String service, String status) {}

    public record QualiteHealthResponse(String status, String service) {}

    @GetMapping({"", "/"})
    public QualiteStatusResponse getStatus() {
        return new QualiteStatusResponse("qualite", "ready");
    }

    @GetMapping("/health")
    public QualiteHealthResponse getHealth() {
        return new QualiteHealthResponse("UP", "qualite");
    }
}