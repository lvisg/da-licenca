package br.com.fatec.apidalicenca.model;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Solicitacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String status;
    @ManyToOne
    private Funcionario solicitante;
    @ManyToOne
    private Licenca licenca;
    private LocalDate data;
    private String justificativa;

    public Solicitacao(){
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public void setSolicitante(Funcionario solicitante) {
        this.solicitante = solicitante;
    }

    public void setAtivo(Licenca licenca) {
        this.licenca = licenca;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
    public void setJustificativa(String justificativa){
        this.justificativa=justificativa;
    }
}
