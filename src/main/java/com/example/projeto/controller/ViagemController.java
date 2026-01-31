package com.example.projeto.controller;

import com.example.projeto.model.Viagem;
import com.example.projeto.service.ViagemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/viagem")
public class ViagemController {
    private final ViagemService viagemService;

    public ViagemController(ViagemService viagemService) {
        this.viagemService = viagemService;
    }

    @GetMapping
    public List<Viagem> listarTodas() {
        return viagemService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Viagem> listarPorId(@PathVariable Integer id) {
        return viagemService.listarPorId(id)
                .map(viagem -> ResponseEntity.ok(viagem))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Viagem> criarViagem(@RequestBody Viagem viagem) {
        Viagem viagemSalva = viagemService.salvar(viagem);
        return new ResponseEntity<>(viagemSalva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarViagem(@PathVariable Integer id) {
        try {
            viagemService.deletar(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
