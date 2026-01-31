package com.example.projeto.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Vaga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "estacao_id")//, referencedColumnName = "id")
    private Estacao estacao;

    @OneToOne
    @JoinColumn(name = "bicicleta_id", referencedColumnName = "id")
    private Bicicleta bicicleta;

    public Vaga() {
    }
    public Vaga(Integer id, Estacao estacao, Bicicleta bicicleta) {
        this.id = id;
        this.estacao = estacao;
        this.bicicleta = bicicleta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Estacao getEstacao() {
        return estacao;
    }

    public void setEstacao(Estacao estacao) {
        this.estacao = estacao;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    @OneToMany
    @JoinColumn()
    private List<Reserva> reservas;
}
