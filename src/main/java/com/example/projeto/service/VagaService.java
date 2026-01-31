package com.example.projeto.service;

import com.example.projeto.model.Vaga;
import com.example.projeto.repository.VagaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VagaService {
    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    public Vaga salvar(Vaga vaga) {
        return vagaRepository.save(vaga);
    }

    public List<Vaga> listarTodas() {
        return vagaRepository.findAll();
    }

    public Optional<Vaga> listarPorId(Integer id) {
        return vagaRepository.findById(id);
    }

    public void deletar(Integer id) {
        if (!vagaRepository.existsById(id)) {
            throw new RuntimeException("Vaga não encontrada!");
        }
        vagaRepository.deleteById(id);
    }
}
