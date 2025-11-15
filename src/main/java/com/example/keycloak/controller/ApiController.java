
package com.example.keycloak.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ApiController {

    @GetMapping("/public")
    public Map<String, String> pub() {
        return Map.of("message", "Public route");
    }

    @PreAuthorize("hasAnyRole('user')")
    @GetMapping("/user")
    public Map<String, String> user(Authentication auth) {
        return Map.of("message", "User OK", "user", auth.getName());
    }

    @PreAuthorize("hasAnyRole('admin')")
    @GetMapping("/admin")
    public Map<String, String> admin(Authentication auth) {
        return Map.of("message", "Admin OK", "user", auth.getName());
    }
}
