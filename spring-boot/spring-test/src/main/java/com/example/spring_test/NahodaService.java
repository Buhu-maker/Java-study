package com.example.spring_test;


import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class NahodaService {

    private final Random randomCislo;

    public NahodaService(Random randomCislo) {
        this.randomCislo = randomCislo;
    }

    int vratRandomCislo(){
        return randomCislo.nextInt(100);
    }
}
