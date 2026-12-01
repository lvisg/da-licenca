package br.com.fatec.apidalicenca.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Licenca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Date dataInicio;
    private Date dataExpiracao;
    @ManyToOne
    private Ativo ativo;

}
