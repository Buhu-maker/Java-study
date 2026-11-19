package com.example.demo;


import jakarta.persistence.*;

@Entity
public class Kniha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nazev;
    @Column(nullable = false)
    private String autor;
    private int rok;
    private String isbn;

    public Kniha(String nazev, String autor, int rok, String isbn) {
        this.nazev = nazev;
        this.autor = autor;
        this.rok = rok;
        this.isbn = isbn;
    }
    protected Kniha() {}

    public Long getId() {
        return id;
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
