package com.example.projeto.controller;

import com.example.projeto.model.Estacao;
import com.example.projeto.service.EstacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estacao")
public class EstacaoController {
    private final EstacaoService estacaoService;

    public EstacaoController(EstacaoService estacaoService) {
        this.estacaoService = estacaoService;
    }

    @GetMapping
    public List<Estacao> listarTodas() {
        return estacaoService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estacao> listarPorId(@PathVariable Integer id) {
        return estacaoService.listarPorId(id)
                .map(estacao -> ResponseEntity.ok(estacao))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estacao> criarEstacao(@RequestBody Estacao estacao) {
        Estacao estacaoSalva = estacaoService.salvar(estacao);
        return new ResponseEntity<>(estacaoSalva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEstacao(@PathVariable Integer id) {
        try {
            estacaoService.deletar(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
