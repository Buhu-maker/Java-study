package com.example.demo;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class KnihyService {

    private final KnihyRozhraniRepository knihyRozhraniRepository;


    public KnihyService(KnihyRozhraniRepository knihyRozhraniRepository) {
        this.knihyRozhraniRepository = knihyRozhraniRepository;
    }

    public KnihyRozhraniRepository getKnihyRpository() {
        return knihyRozhraniRepository;
    }

    public List<Kniha> vypisKnihy(){
        return knihyRozhraniRepository.vratKnihy();
    }


    public int pocetKnih(){
        return vypisKnihy().size();
    }

    public Kniha nejstarsiKniha(){
        List<Kniha> seznamKnih = this.vypisKnihy();
        Kniha nejstarsi = seznamKnih.get(0);
        for(Kniha k : seznamKnih){
            if (k.getRok()< nejstarsi.getRok()){
                nejstarsi = k;
            }
        }
        return nejstarsi;
        }
    }

