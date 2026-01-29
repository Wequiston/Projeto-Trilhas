package br.com.projeto.model;

public class Ponto {
    private int log;
    private int lat;

    public Ponto(int log, int lat) {
        this.log = log;
        this.lat = lat;
    }

    @Override
    public String toString() {
        return "Ponto [log=" + log + ", lat=" + lat + "]";
    }
}