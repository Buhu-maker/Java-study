package com.example.demo;


import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class KnihyRepository implements KnihyRozhraniRepository {

    private List<Kniha> knihy = new ArrayList<>();

    public void naplnKnihy(){
        knihy.add(new Kniha("1984","George Orwell", 1949, "123456789"));
        knihy.add(new Kniha("Dune","Frank Herbert", 1965, "123456789"));
        knihy.add(new Kniha("Hobit","J. R. R. Tolkien", 1937, "123456789"));
        knihy.add(new Kniha("Farma zvířat","George Orwell",1945, "123456789"));
        knihy.add(new Kniha("Pan prsten","J. R. R. Tolkien",1954, "123456789"));
    }

    public KnihyRepository() {
        naplnKnihy();
    }

    @Override
    public List<Kniha> vratKnihy() {
        return List.copyOf(knihy);
    }

    @Override
    public void pridejKnihu(Kniha kniha) {
        knihy.add(kniha);
    }


}
