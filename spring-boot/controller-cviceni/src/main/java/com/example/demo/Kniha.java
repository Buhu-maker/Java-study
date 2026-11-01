package com.example.demo;



public class Kniha {

    private String nazev;
    private String autor;
    private int rok;
    private String isbn;

    public Kniha(String nazev, String autor, int rok, String isbn) {
        this.nazev = nazev;
        this.autor = autor;
        this.rok = rok;
        this.isbn = isbn;
    }

    public String getIsbn() {
        return isbn;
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
