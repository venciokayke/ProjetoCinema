package org.model;

import java.util.List;

public class Sala {

    private long id;
    private int capacidade;
    private List<Sessao> sessoes;

    public Sala(long id, int capacidade, List<Sessao> sessoes) {
        this.id = id;
        this.capacidade = capacidade;
        this.sessoes = sessoes;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public List<Sessao> getSessoes() {
        return sessoes;
    }

    public void setSessoes(List<Sessao> sessoes) {
        this.sessoes = sessoes;
    }
}
