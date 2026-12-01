package br.com.fatec.apidalicenca.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private BigDecimal orcamento;
    @OneToOne
    private Gestor gestor;
    public Departamento() {
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
