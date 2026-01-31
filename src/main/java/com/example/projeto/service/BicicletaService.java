package com.example.projeto.service;

import com.example.projeto.model.Bicicleta;
import com.example.projeto.repository.BicicletaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BicicletaService {
    private final BicicletaRepository bicicletaRepository;

    public BicicletaService(BicicletaRepository bicicletaRepository) {
        this.bicicletaRepository = bicicletaRepository;
    }

    public Bicicleta salvar(Bicicleta bicicleta) {
        return bicicletaRepository.save(bicicleta);
    }

    public List<Bicicleta> listarTodas() {
        return bicicletaRepository.findAll();
    }

    public Optional<Bicicleta> listarPorId(Integer id) {
        return bicicletaRepository.findById(id);
    }

    public void deletar(Integer id) {
        if (!bicicletaRepository.existsById(id)) {
            throw new RuntimeException("Bicicleta não encontrada!");
        }
        bicicletaRepository.deleteById(id);
    }
}
