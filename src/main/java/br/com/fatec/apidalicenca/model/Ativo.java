package br.com.fatec.apidalicenca.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
@Entity
public class Ativo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    public String formaCobrnca;
    private BigDecimal preco;
    @ManyToOne
    public Distribuidor distribuidor;
    private String desenvolvedor;

    public Ativo() {
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setFormaCobrnca(String formaCobrnca) {
        this.formaCobrnca = formaCobrnca;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public void setDistribuidor(Distribuidor distribuidor) {
        this.distribuidor = distribuidor;
    }

    public void setDesenvolvedor(String desenvolvedor) {
        this.desenvolvedor = desenvolvedor;
    }
}
