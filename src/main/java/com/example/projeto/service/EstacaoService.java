package com.example.projeto.service;

import com.example.projeto.model.Estacao;
import com.example.projeto.repository.EstacaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstacaoService {
    private final EstacaoRepository estacaoRepository;

    public EstacaoService(EstacaoRepository estacaoRepository) {
        this.estacaoRepository = estacaoRepository;
    }

    public Estacao salvar(Estacao estacao) {
        return estacaoRepository.save(estacao);
    }

    public List<Estacao> listarTodas() {
        return estacaoRepository.findAll();
    }

    public Optional<Estacao> listarPorId(Integer id) {
        return estacaoRepository.findById(id);
    }

    public void deletar(Integer id) {
        if (!estacaoRepository.existsById(id)) {
            throw new RuntimeException("Estacao não encontrada!");
        }
        estacaoRepository.deleteById(id);
    }
}
