package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

import java.util.List;

@Service
public class KnihyService {

    private final KnihyRozhraniRepository knihyRozhraniRepository;
    private final AutorRepository autorRepository;


    public KnihyService(KnihyRozhraniRepository knihyRozhraniRepository, AutorRepository autorRepository) {
        this.knihyRozhraniRepository = knihyRozhraniRepository;
        this.autorRepository = autorRepository;
    }

    public List<Kniha> vypisKnihy() {
        return knihyRozhraniRepository.findAll();
    }

    public List<KnihaDto> vypisKnihyDto() {
        List<Kniha> knihy = vypisKnihy();
        return knihy.stream().map(k -> naDto(k)).toList();
    }


    public long pocetKnih() {
        return knihyRozhraniRepository.count();
    }

    public Optional<KnihaDto> nejstarsiKniha() {
        Optional<Kniha> vybranaNejstarsi = knihyRozhraniRepository.findFirstByOrderByRokAsc();
                return vybranaNejstarsi.map(k -> naDto(k));

    }
    public Optional<KnihaDto> knihaPodleID(long id) {
        Optional<Kniha> indexovanaKniha = knihyRozhraniRepository.findById(id);
            return indexovanaKniha.map(k -> naDto(k));

    }

    public List<KnihaDto> seznamKnihPodleAutora(String autor) {
        if (autor == null) {
            return vypisKnihyDto();
        } else {
            List<Kniha> nalezenePodleAutora =  knihyRozhraniRepository.findByAutorIgnoreCase(autor);
            return nalezenePodleAutora.stream().map(k -> naDto(k)).toList();
        }
    }

    private Autor najdiNeboVytvor(String jmeno) {
        return autorRepository.findByJmenoIgnoreCase(jmeno)
                .orElseGet(() -> autorRepository.save(new Autor(jmeno)));
    }

    public KnihaDto pridejKnihu(NovaKniha novaKniha) {
            if (knihyRozhraniRepository.existsByNazevIgnoreCase(novaKniha.nazev())) {
                throw new DuplicitniKnihaException("Kniha " + novaKniha.nazev() + " už existuje v seznamu");
            }
            Kniha kniha = new Kniha(novaKniha.nazev(), najdiNeboVytvor(novaKniha.autor()), novaKniha.rok(), "neuvedeno");
            Kniha nova = knihyRozhraniRepository.save(kniha);
            return naDto(nova);
        }


    private KnihaDto naDto(Kniha kniha) {
        return new KnihaDto(kniha.getNazev(), kniha.getAutor().getJmeno(), kniha.getRok());
    }


    public VysledekImportu pridejKnihy(List<NovaKniha> pridaneKnihyNoveList) {
        List<KnihaDto> pridaneKnihyDto = new ArrayList<>();
        List<String> preskoceneKnihy = new ArrayList<>();
        for (NovaKniha novaKniha : pridaneKnihyNoveList) {
            try{pridaneKnihyDto.add(pridejKnihu(novaKniha));} catch (DuplicitniKnihaException e) {
                preskoceneKnihy.add(novaKniha.nazev());
            }
        }
      return new VysledekImportu(pridaneKnihyDto, preskoceneKnihy);
    }


}

