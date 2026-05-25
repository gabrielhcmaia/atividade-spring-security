package com.atividade.springsecurity.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listarProdutos() {
        List<Map<String, Object>> produtos = List.of(
            Map.of("id", 1, "nome", "Notebook", "preco", 3500.00),
            Map.of("id", 2, "nome", "Mouse", "preco", 120.00),
            Map.of("id", 3, "nome", "Teclado", "preco", 250.00)
        );
        return ResponseEntity.ok(produtos);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criarProduto(@RequestBody Map<String, Object> produto) {
        produto.put("id", 4);
        return ResponseEntity.status(201).body(produto);
    }
}
