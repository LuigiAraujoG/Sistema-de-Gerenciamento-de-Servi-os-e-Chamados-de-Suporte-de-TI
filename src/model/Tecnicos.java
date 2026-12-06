package model;

import model.enuns.Situacao;

public class Tecnicos {
    private int id;
    private String nome;
    private String especialidade;
    private Situacao situacao;

    public Tecnicos(int id, String nome, String especialidade, Situacao situacao) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
        this.situacao = situacao;
    }

    public int getID() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

}