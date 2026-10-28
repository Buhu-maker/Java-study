package com.example.demo;

import org.springframework.web.bind.annotation.*;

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

    public record Pocet(int pocet){}
    @GetMapping("/pocet")
    public Pocet pocetKnihy(){
        int pocet = knihyService.pocetKnih();
        return new Pocet(pocet);
    }

    @GetMapping("/nejstarsi")
    public Kniha nejstarsi(){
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


    //vrací knihy podle indexu v listu s knihami
    @GetMapping("/knihy/{index}")
    public Kniha vratKnihuPodleIndexu(@PathVariable int index){
        return knihyService.knihaPodleIndexu(index);
    }


    //vrací knihy podle autora v parametru
    @GetMapping("/knihy")
    public List<Kniha> filtrKnihPodleAutora(@RequestParam(required = false) String autor){
        return knihyService.seznamKnihPodleAutora(autor);
    }


    @PostMapping("/knihy")
    public Kniha pridejKnihu(@RequestBody NovaKniha novaKniha){
        return knihyService.pridejKnihu(novaKniha);
    }



}
