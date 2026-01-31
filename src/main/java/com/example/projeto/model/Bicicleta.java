package com.example.projeto.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Bicicleta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "ultima_viagem_id", referencedColumnName = "id")
    private Viagem ultima_viagem;

    public Bicicleta() {
    }
    public Bicicleta(Integer id, Viagem ultima_viagem) {
        this.id = id;
        this.ultima_viagem = ultima_viagem;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Viagem getUltima_viagem() {
        return ultima_viagem;
    }

    public void setUltima_viagem(Viagem ultima_viagem) {
        this.ultima_viagem = ultima_viagem;
    }

    @OneToMany
    @JoinColumn()
    private List<Viagem> viagens;

    @OneToOne
    @JoinColumn()
    private Vaga vaga;
}
