package org.model;

import java.util.Date;
import java.util.List;

public class Sessao {

    private long id;
    private Sala sala;
    private Date horario;
    private Filme filme;
    private List<Ingresso> ingressos;

    public Sessao(long id, Sala sala, Date horario, Filme filme, List<Ingresso> ingressos) {
        this.id = id;
        this.sala = sala;
        this.horario = horario;
        this.filme = filme;
        this.ingressos = ingressos;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public Date getHorario() {
        return horario;
    }

    public void setHorario(Date horario) {
        this.horario = horario;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public List<Ingresso> getIngressos() {
        return ingressos;
    }

    public void setIngressos(List<Ingresso> ingressos) {
        this.ingressos = ingressos;
    }
}
