package com.pluralsight.northwindapi.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class MeController {
    @GetMapping("/api/me")
    @PreAuthorize("isAuthenticated()")
    public String whoAmI(Principal principal) {
        return "Hello, " + principal.getName();
    }
}
