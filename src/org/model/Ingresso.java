package org.model;

public class Ingresso {

    private long id;
    private Sessao sessao;
    private Cliente cliente;
    private Funcionario funcionario;
    private Enum tipo;

    public Ingresso(long id, Sessao sessao, Cliente cliente, Funcionario funcionario, Enum tipo) {
        this.id = id;
        this.sessao = sessao;
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.tipo = tipo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Enum getTipo() {
        return tipo;
    }

    public void setTipo(Enum tipo) {
        this.tipo = tipo;
    }
}
