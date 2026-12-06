package model;

import model.enuns.Setor;

public class Usuario {
    private int id;
    private String nome;
    private Setor setor;
    private String contato;
    
    public Usuario(int id, String nome, Setor setor, String contato) {
        this.id = id;
        this.nome = nome;
        this.setor = setor;
        this.contato = contato;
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
    
    public Setor getSetor() {
        return setor;
    }
    public void setSetor(Setor setor) {
        this.setor = setor;
    }
    
    
    public String getContato() {
        return contato;
    }
    public void setContato(String contato) {
        this.contato = contato;
    }


}