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

    public List<KnihaDto> vypisKnihyDto(){
        List<Kniha> knihy = vypisKnihy();
        return knihy.stream().map(k -> naDto(k)).toList();
    }


    public int pocetKnih() {
        return vypisKnihy().size();
    }

    public KnihaDto nejstarsiKniha() {
        List<Kniha> seznamKnih = this.vypisKnihy();
        if (seznamKnih.isEmpty()) {
            return null;
        } else {
            Kniha nejstarsi = seznamKnih.get(0);
            for (Kniha k : seznamKnih) {
                if (k.getRok() < nejstarsi.getRok()) {
                    nejstarsi = k;
                }
            }
            return naDto(nejstarsi);
        }
    }

    public KnihaDto knihaPodleIndexu(int index) {
        List<Kniha> seznam = vypisKnihy();
        if (index < seznam.size() && index >= 0) {
        return naDto(seznam.get(index));} else  {
            return null;
        }
    }

    public List<KnihaDto> seznamKnihPodleAutora(String autor) {
        if (autor == null) {
            return vypisKnihyDto();
        } else {
            List<Kniha> knihyKFiltrovani = vypisKnihy();
            return knihyKFiltrovani.stream().filter(k -> k.getAutor().equalsIgnoreCase(autor)).map(k -> naDto(k)).toList();
        }
    }


    public KnihaDto pridejKnihu(NovaKniha novaKniha) {
        List<Kniha> existujiciKnihy = vypisKnihy();
        boolean existuje = existujiciKnihy.stream().anyMatch(k -> k.getNazev().equalsIgnoreCase(novaKniha.nazev()));
        if (existuje) {
            throw new DuplicitniKnihaException("Kniha "+ novaKniha.nazev() + " už existuje v seznamu");
        }
            Kniha kniha = new Kniha(novaKniha.nazev(), novaKniha.autor(), novaKniha.rok(), "neuvedeno");
            knihyRozhraniRepository.pridejKnihu(kniha);
            return naDto(kniha);
    }
    private KnihaDto naDto(Kniha kniha){
        return new KnihaDto(kniha.getNazev(), kniha.getAutor(), kniha.getRok());
    }


}

