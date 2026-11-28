package com.example.demo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Autor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String jmeno;

    protected Autor(){}
    public Autor(String jmeno) {
        this.jmeno=jmeno;}

    public String getJmeno() {
        return jmeno;
    }
    public Long getId() {return id;}

    @OneToMany(mappedBy = "autor")
    private List<Kniha> knihy = new ArrayList<>();
}
