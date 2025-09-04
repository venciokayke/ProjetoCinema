package org.model;

import java.util.List;

public class Funcionario {

    private long id;
    private String nome;
    private List<Ingresso> ingressosVendidos;

    public Funcionario(long id, String nome, List<Ingresso> ingressosVendidos) {
        this.id = id;
        this.nome = nome;
        this.ingressosVendidos = ingressosVendidos;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Ingresso> getIngressosVendidos() {
        return ingressosVendidos;
    }

    public void setIngressosVendidos(List<Ingresso> ingressosVendidos) {
        this.ingressosVendidos = ingressosVendidos;
    }
}
