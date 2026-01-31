package com.example.projeto.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    private Usuario usuario;

    @OneToOne
    @JoinColumn(name = "vaga_id", referencedColumnName = "id")
    private Vaga vaga;

    private LocalDateTime tempo_inicio;

    public Reserva() {
    }
    public Reserva(Integer id, Usuario usuario, Vaga vaga, LocalDateTime tempo_inicio) {
        this.id = id;
        this.usuario = usuario;
        this.vaga = vaga;
        this.tempo_inicio = tempo_inicio;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Vaga getVaga() {
        return vaga;
    }

    public void setVaga(Vaga vaga) {
        this.vaga = vaga;
    }

    public LocalDateTime getTempo_inicio() {
        return tempo_inicio;
    }

    public void setTempo_inicio(LocalDateTime tempo_inicio) {
        this.tempo_inicio = tempo_inicio;
    }
}
