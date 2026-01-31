package com.example.projeto.controller;

import com.example.projeto.model.Bicicleta;
import com.example.projeto.service.BicicletaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bicicleta")
public class BicicletaController {
    private final BicicletaService bicicletaService;

    public BicicletaController(BicicletaService bicicletaService) {
        this.bicicletaService = bicicletaService;
    }

    @GetMapping
    public List<Bicicleta> listarTodas() {
        return bicicletaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bicicleta> listarPorId(@PathVariable Integer id) {
        return bicicletaService.listarPorId(id)
                .map(bicicleta -> ResponseEntity.ok(bicicleta))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Bicicleta> criarBicicleta(@RequestBody Bicicleta bicicleta) {
        Bicicleta bicicletaSalva = bicicletaService.salvar(bicicleta);
        return new ResponseEntity<>(bicicletaSalva, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarBicicleta(@PathVariable Integer id) {
        try {
            bicicletaService.deletar(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}
