package com.budaqli.buda_auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Testcontroller {

    @GetMapping("/auth/health")
    public String health() {
        return "Auth service is alive";
    }
}
