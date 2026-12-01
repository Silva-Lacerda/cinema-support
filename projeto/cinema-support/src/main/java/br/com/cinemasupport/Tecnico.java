package br.com.cinemasupport;

public class Tecnico {
    private int id;
    private String nome;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Tecnico(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }
}
