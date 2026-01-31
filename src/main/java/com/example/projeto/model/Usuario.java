package com.example.projeto.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private String nome;
    private String cpf;
    private String numero_cartao;

    public Usuario() {
    }
    public Usuario(Integer id, String nome, String cpf, String numero_cartao) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.numero_cartao = numero_cartao;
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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNumero_cartao() {
        return numero_cartao;
    }

    public void setNumero_cartao(String numero_cartao) {
        this.numero_cartao = numero_cartao;
    }

    @OneToMany
    @JoinColumn()
    private List<Reserva> reservas;

    @OneToMany
    @JoinColumn()
    private List<Viagem> viagens;
}
