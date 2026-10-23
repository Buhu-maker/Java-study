package com.example.spring_test;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UkolController {

    private final UkolService ukolService;
    public record Prehled(List<String> ukoly, int pocetUkolu){}

    public UkolController(UkolService ukolService) {
        this.ukolService = ukolService;
    }

    @GetMapping("/ukoly")
    public Prehled prehled() {
        List<String> vypisUkoly = ukolService.getRepo().najdiVse();
        int pocetUkolu = ukolService.pocetUkolu();
        return new Prehled(vypisUkoly, pocetUkolu);
    }


}
