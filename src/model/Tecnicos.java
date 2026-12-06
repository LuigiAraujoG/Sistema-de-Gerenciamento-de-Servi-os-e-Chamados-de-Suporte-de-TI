package model;

import java.util.UUID;

import model.enuns.Situacao;
import util.GeradorId;

public class Tecnicos {
    private GeradorId geradorId = new GeradorId();
    private long id;
    private String nome;
    private String especialidade;
    private Situacao situacao;

    public Tecnicos(String nome, String especialidade, Situacao situacao) {
        this.id = geradorId.gerarProximoId();
        this.nome = nome;
        this.especialidade = especialidade;
        this.situacao = situacao;
    }

    public long getID() {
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