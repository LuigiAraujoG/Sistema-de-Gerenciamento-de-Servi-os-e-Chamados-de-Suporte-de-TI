package model;

public class Categoria {
    private final String id;
    private final String nome;

    public Categoria(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String getId() {return id;}
    public String getNome() {return nome;}

    @Override
    public String toString() { return id + " - " + nome; }
}
