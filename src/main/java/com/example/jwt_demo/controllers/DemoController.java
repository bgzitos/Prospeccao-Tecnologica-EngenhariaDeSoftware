package com.example.jwt_demo.controllers;

import com.example.jwt_demo.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final JwtService jwtService;

    public DemoController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/auth/login")
    public ResponseEntity<String> login(@RequestParam String username) {
        String token = jwtService.generateToken(username);
        return ResponseEntity.ok(token);
    }

    //endpoint privado e protegido
    @GetMapping("/recurso-protegido")
    public ResponseEntity<String> protectedRoute() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok("Acesso liberado! O token foi validado com sucesso. Usuário logado: " + username);
    }
}
