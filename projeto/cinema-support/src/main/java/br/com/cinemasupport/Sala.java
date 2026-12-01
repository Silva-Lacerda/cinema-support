package br.com.cinemasupport;

public class Sala {
    private int id;
    private int numero;
    private String modeloProjetor;
    private String modeloProcessadorAudio;
    //Variavel de referencia para apontar objeto
    private Cinema cinema;

    public int getId() {
        return id;
    }

    public int getNumero() {
        return numero;
    }

    public String getModeloProcessadorAudio() {
        return modeloProcessadorAudio;
    }

    public String getModeloProjetor() {
        return modeloProjetor;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public Sala(int id, int numero, String modeloProjetor, String modeloProcessadorAudio, Cinema cinema) {
        this.id = id;
        this.numero = numero;
        this.modeloProjetor = modeloProjetor;
        this.modeloProcessadorAudio = modeloProcessadorAudio;
        this.cinema = cinema;
    }
}
