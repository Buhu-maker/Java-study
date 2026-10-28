package com.example.demo;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class KnihyService {

    private final KnihyRozhraniRepository knihyRozhraniRepository;


    public KnihyService(KnihyRozhraniRepository knihyRozhraniRepository) {
        this.knihyRozhraniRepository = knihyRozhraniRepository;
    }

    public List<Kniha> vypisKnihy() {
        return knihyRozhraniRepository.vratKnihy();
    }


    public int pocetKnih() {
        return vypisKnihy().size();
    }

    public Kniha nejstarsiKniha() {
        List<Kniha> seznamKnih = this.vypisKnihy();
        Kniha nejstarsi = seznamKnih.get(0);
        for (Kniha k : seznamKnih) {
            if (k.getRok() < nejstarsi.getRok()) {
                nejstarsi = k;
            }
        }
        return nejstarsi;
    }

    public Kniha knihaPodleIndexu(int index) {
        return vypisKnihy().get(index);
    }

    public List<Kniha> seznamKnihPodleAutora(String autor) {
        List<Kniha> knihyKFiltrovani = vypisKnihy();
        if (autor == null) {
            return knihyKFiltrovani;
        } else {
            return knihyKFiltrovani.stream().filter(k -> k.getAutor().equalsIgnoreCase(autor)).toList();
        }
    }


    public Kniha pridejKnihu(NovaKniha novaKniha){
        Kniha kniha = new Kniha(novaKniha.nazev(), novaKniha.autor(), novaKniha.rok());
        knihyRozhraniRepository.pridejKnihu(kniha);
        return kniha;
    }


}

