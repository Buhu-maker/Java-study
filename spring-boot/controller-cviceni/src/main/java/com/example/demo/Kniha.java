package com.example.demo;



public class Kniha {

    private String nazev;
    private String autor;
    private int rok;

    public Kniha(String nazev, String autor, int rok) {
        this.nazev = nazev;
        this.autor = autor;
        this.rok = rok;
    }

    public String getNazev() {
        return nazev;
    }

    public String getAutor() {
        return autor;
    }

    public int getRok() {
        return rok;
    }
}
