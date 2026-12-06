package model;

import java.util.UUID;

import model.enuns.Situacao;
import util.GeradorId;

public class Tecnicos {
    private GeradorId geradorId = new GeradorId();
    private String id;
    private String nome;
    private String especialidade;
    private Situacao situacao;

    public Tecnicos(String nome, String especialidade, Situacao situacao) {
        this.id = geradorId.gerarIdUuid();
        this.nome = nome;
        this.especialidade = especialidade;
        this.situacao = situacao;
    }

    public String getID() {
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