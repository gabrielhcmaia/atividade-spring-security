package com.atividade.springsecurity.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listarUsuarios() {
        List<Map<String, Object>> usuarios = List.of(
            Map.of("id", 1, "nome", "Gabriel", "email", "gabriel@email.com"),
            Map.of("id", 2, "nome", "Maria", "email", "maria@email.com")
        );
        return ResponseEntity.ok(usuarios);
    }
}
