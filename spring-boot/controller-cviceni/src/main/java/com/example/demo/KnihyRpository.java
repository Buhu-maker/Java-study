package com.example.demo;


import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class KnihyRpository implements KnihyRozhraniRepository {

    private List<Kniha> knihy = new ArrayList<>();
    Kniha kniha1 = new Kniha("1984","George Orwell", 1949);
    Kniha kniha2 = new Kniha("Dune","Frank Herbert", 1965);
    Kniha kniha3 = new Kniha("Hobit","J. R. R. Tolkien", 1937);
    Kniha kniha4 = new Kniha("Farma zvířat","George Orwell",1945);
    Kniha kniha5 = new Kniha("Pan prsten","J. R. R. Tolkien",1954);


    public void naplnKnihy(){
        knihy.add(kniha1);
        knihy.add(kniha2);
        knihy.add(kniha3);
        knihy.add(kniha4);
        knihy.add(kniha5);
    }

    public KnihyRpository() {
        naplnKnihy();
    }

    @Override
    public List<Kniha> vratKnihy() {
        return knihy;
    }
}
