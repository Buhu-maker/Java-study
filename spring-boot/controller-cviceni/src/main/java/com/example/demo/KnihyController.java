package com.example.demo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knihovna")
public class KnihyController {


    private final KnihovnaUvitaniService knihovnaUvitaniService;
    private final KnihyService knihyService;
    private final AutorRepository autorRepository;
    private final KnihyImportService knihyImportService;

    @GetMapping("/nazev")
    public String uvod(){
        return knihovnaUvitaniService.getUvitani();
    }


    public KnihyController(KnihovnaUvitaniService knihovnaUvitaniService, KnihyService knihyService, AutorRepository autorRepository, KnihyImportService knihyImportService) {
        this.knihovnaUvitaniService = knihovnaUvitaniService;
        this.knihyService = knihyService;
        this.autorRepository = autorRepository;
        this.knihyImportService = knihyImportService;
    }

    public record Pocet(long pocet){}
    @GetMapping("/pocet")
    public Pocet pocetKnihy(){
        long pocet = knihyService.pocetKnih();
        return new Pocet(pocet);
    }

    @GetMapping("/nejstarsi")
    public ResponseEntity<KnihaDto> nejstarsi() {
        return knihyService.nejstarsiKniha().map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    public record Prehled(String nazev, long pocet, List<KnihaDto> knihy){}
    @GetMapping("/prehled")
    public Prehled prehledKnih() {
        String nazev = knihovnaUvitaniService.getUvitani();
        long pocet = knihyService.pocetKnih();
        List<KnihaDto> listKnih = knihyService.vypisKnihyDto();
        return new Prehled(nazev, pocet, listKnih);
    }


    //vrací knihy podle indexu v listu s knihami
    @GetMapping("/knihy/{id}")
    public ResponseEntity<KnihaDto> vratKnihuPodleIndexu(@PathVariable @Min(0) long id){
        return  knihyService.knihaPodleID(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }


    //vrací knihy podle autora v parametru
    @GetMapping("/knihy")
    public List<KnihaDto> filtrKnihPodleAutora(@RequestParam(required = false) String autor){
        return knihyService.seznamKnihPodleAutora(autor);
    }


    @PostMapping("/knihy")
    public ResponseEntity<KnihaDto> pridejKnihu(@Valid @RequestBody NovaKniha novaKniha){
        KnihaDto kniha = knihyService.pridejKnihu(novaKniha);
        return ResponseEntity.status(HttpStatus.CREATED).body(kniha);
    }


    @PostMapping("/knihy-hromadne")
    public ResponseEntity<VysledekImportu> pridejKnihy(@RequestBody List<NovaKniha> knihy){
        VysledekImportu vysledek = knihyImportService.pridejKnihy(knihy);
        return ResponseEntity.status(HttpStatus.CREATED).body(vysledek);
    }


    @GetMapping("knihy-stranky")
    public PagedModel<KnihaDto> stranky(@RequestParam(defaultValue = "0") @Min(0) int page,
                                         @RequestParam(defaultValue = "10") @Min(1) @Max(20) int size){
        return new PagedModel<>(knihyService.najdiStranku(page, size));


    }


}
