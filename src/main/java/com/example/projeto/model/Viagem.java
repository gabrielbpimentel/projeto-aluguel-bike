package com.example.projeto.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Viagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    private Usuario usuario;

    @OneToOne
    @JoinColumn(name = "bicicleta_id", referencedColumnName = "id")
    private Bicicleta bicicleta;

    @OneToOne
    @JoinColumn(name = "estacao_inicio_id", referencedColumnName = "id")
    private Estacao estacao_inicio;

    @OneToOne
    @JoinColumn(name = "estacao_fim_id", referencedColumnName = "id")
    private Estacao estacao_fim;

    private LocalDateTime tempo_inicio;
    private LocalDateTime tempo_fim;

    public Viagem() {
    }
    public Viagem(Integer id, Usuario usuario, Bicicleta bicicleta, Estacao estacao_inicio, Estacao estacao_fim, LocalDateTime tempo_inicio, LocalDateTime tempo_fim) {
        this.id = id;
        this.usuario = usuario;
        this.bicicleta = bicicleta;
        this.estacao_inicio = estacao_inicio;
        this.estacao_fim = estacao_fim;
        this.tempo_inicio = tempo_inicio;
        this.tempo_fim = tempo_fim;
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

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    public Estacao getEstacao_inicio() {
        return estacao_inicio;
    }

    public void setEstacao_inicio(Estacao estacao_inicio) {
        this.estacao_inicio = estacao_inicio;
    }

    public Estacao getEstacao_fim() {
        return estacao_fim;
    }

    public void setEstacao_fim(Estacao estacao_fim) {
        this.estacao_fim = estacao_fim;
    }

    public LocalDateTime getTempo_inicio() {
        return tempo_inicio;
    }

    public void setTempo_inicio(LocalDateTime tempo_inicio) {
        this.tempo_inicio = tempo_inicio;
    }

    public LocalDateTime getTempo_fim() {
        return tempo_fim;
    }

    public void setTempo_fim(LocalDateTime tempo_fim) {
        this.tempo_fim = tempo_fim;
    }
}
