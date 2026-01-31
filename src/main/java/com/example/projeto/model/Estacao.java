package com.example.projeto.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Estacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private String nome;
    //private String local;

    public Estacao() {
    }
    public Estacao(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @OneToMany()
    //@JoinColumn()
    private List<Viagem> viagens;

    @OneToMany(mappedBy = "estacao")
    //@JoinColumn()
    private List<Vaga> vagas;
}
