package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KnihyImportService {

    private final KnihyService knihyService;

    public KnihyImportService(KnihyService knihyService) {
        this.knihyService = knihyService;
    }

    public VysledekImportu pridejKnihy(List<NovaKniha> pridaneKnihyNoveList) {
        List<KnihaDto> pridaneKnihyDto = new ArrayList<>();
        List<String> preskoceneKnihy = new ArrayList<>();
        for (NovaKniha novaKniha : pridaneKnihyNoveList) {
            try{pridaneKnihyDto.add(knihyService.pridejKnihu(novaKniha));} catch (DuplicitniKnihaException e) {
                preskoceneKnihy.add(novaKniha.nazev());
            }
        }
        return new VysledekImportu(pridaneKnihyDto, preskoceneKnihy);
    }
}
