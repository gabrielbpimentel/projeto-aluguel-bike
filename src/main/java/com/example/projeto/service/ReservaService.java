package com.example.projeto.service;

import com.example.projeto.model.Reserva;
import com.example.projeto.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public Reserva salvar(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    public Optional<Reserva> listarPorId(Integer id) {
        return reservaRepository.findById(id);
    }

    public void deletar(Integer id) {
        if (!reservaRepository.existsById(id)) {
            throw new RuntimeException("Reserva não encontrada!");
        }
        reservaRepository.deleteById(id);
    }
}
