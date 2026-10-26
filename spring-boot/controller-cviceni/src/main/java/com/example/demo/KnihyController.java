package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/knihovna")
public class KnihyController {


    private final KnihovnaUvitaniService knihovnaUvitaniService;
    private final KnihyService knihyService;

    @GetMapping("/nazev")
    public String uvod(){
        return knihovnaUvitaniService.getUvitani();
    }


    public KnihyController(KnihovnaUvitaniService knihovnaUvitaniService, KnihyService knihyService) {
        this.knihovnaUvitaniService = knihovnaUvitaniService;
        this.knihyService = knihyService;
    }

    @GetMapping("/knihy")
    public List<Kniha> vratKnihy(){
        return knihyService.vypisKnihy();
    }

    public record Pocet(int pocet){}
    @GetMapping("/pocet")
    public Pocet pocetKnihy(){
        int pocet = knihyService.pocetKnih();
        return new Pocet(pocet);
    }

    @GetMapping("/nejstarsi")
    public Kniha nejstarši(){
        return knihyService.nejstarsiKniha();
    }

    public record Prehled(String nazev, int pocet, List<Kniha> knihy){}
    @GetMapping("/prehled")
    public Prehled prehledKnih() {
        String nazev = knihovnaUvitaniService.getUvitani();
        int pocet = knihyService.pocetKnih();
        List<Kniha> listKnih = knihyService.vypisKnihy();
        return new Prehled(nazev, pocet, listKnih);
    }



}
