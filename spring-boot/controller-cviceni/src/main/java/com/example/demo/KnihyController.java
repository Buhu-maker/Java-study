package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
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
    public ResponseEntity<Kniha> nejstarsi() {
        Kniha kniha = knihyService.nejstarsiKniha();
        if (kniha != null) {
            return ResponseEntity.ok(kniha);
        } else {
            return ResponseEntity.notFound().build();
        }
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
    public ResponseEntity<Kniha> vratKnihuPodleIndexu(@PathVariable int index){
        Kniha kniha = knihyService.knihaPodleIndexu(index);
        if (kniha != null){
        return ResponseEntity.ok(kniha);} else {
            return ResponseEntity.notFound().build();

        }
    }


    //vrací knihy podle autora v parametru
    @GetMapping("/knihy")
    public List<Kniha> filtrKnihPodleAutora(@RequestParam(required = false) String autor){
        return knihyService.seznamKnihPodleAutora(autor);
    }


    @PostMapping("/knihy")
    public ResponseEntity<Kniha> pridejKnihu(@RequestBody NovaKniha novaKniha){
        Kniha kniha = knihyService.pridejKnihu(novaKniha);
        return ResponseEntity.status(HttpStatus.CREATED).body(kniha);
    }



}
