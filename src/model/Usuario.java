package model;

import model.enuns.Setor;

public class Usuario {
    private int ID;
    private String nome;
    private Setor setor;
    private String contato;
    
    public Usuario(int iD, String nome, Setor setor, String contato) {
        ID = iD;
        this.nome = nome;
        this.setor = setor;
        this.contato = contato;
    }

    public int getID() {
        return ID;
    }
    public void setID(int iD) {
        ID = iD;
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