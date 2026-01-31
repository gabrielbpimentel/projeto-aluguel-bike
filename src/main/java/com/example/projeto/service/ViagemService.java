package com.example.projeto.service;

import com.example.projeto.model.Viagem;
import com.example.projeto.repository.ViagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ViagemService {
    private final ViagemRepository viagemRepository;

    public ViagemService(ViagemRepository viagemRepository) {
        this.viagemRepository = viagemRepository;
    }

    public Viagem salvar(Viagem viagem) {
        return viagemRepository.save(viagem);
    }

    public List<Viagem> listarTodas() {
        return viagemRepository.findAll();
    }

    public Optional<Viagem> listarPorId(Integer id) {
        return viagemRepository.findById(id);
    }

    public void deletar(Integer id) {
        if (!viagemRepository.existsById(id)) {
            throw new RuntimeException("Viagem não encontrada!");
        }
        viagemRepository.deleteById(id);
    }
}
