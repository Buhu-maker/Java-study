package com.example.demo;


import jakarta.persistence.*;

@Entity
public class Kniha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nazev;

    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;

    private int rok;
    private String isbn;

    public Kniha(String nazev, Autor autor, int rok, String isbn) {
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

    public Autor getAutor() {
        return autor;
    }

    public int getRok() {
        return rok;
    }
}
