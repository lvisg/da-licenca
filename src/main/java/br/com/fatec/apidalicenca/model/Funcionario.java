package br.com.fatec.apidalicenca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
@Entity
public class Funcionario extends Usuario{
    @ManyToOne
    private Departamento departamento;
    public Funcionario(){
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
}
