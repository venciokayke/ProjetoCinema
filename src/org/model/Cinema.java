package org.model;

import java.util.List;

public class Cinema {

    private String nome;
    private List<Sala> sala;

    public Cinema(String nome, List<Sala> sala) {
        this.nome = nome;
        this.sala = sala;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Sala> getSala() {
        return sala;
    }

    public void setSala(List<Sala> sala) {
        this.sala = sala;
    }
}
