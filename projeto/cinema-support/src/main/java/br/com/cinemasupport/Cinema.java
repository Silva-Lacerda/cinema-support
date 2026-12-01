package br.com.cinemasupport;

public class Cinema {
    private int id;
    private String cidade;

    public int getId() {
        return id;
    }

    public String getCidade() {
        return cidade;
    }

    public Cinema (int id, String cidade) {
        this.id = id;
        this.cidade = cidade;
    }
}
