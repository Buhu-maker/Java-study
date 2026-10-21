package com.example.spring_test;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class NahodaService {

    private final Random randomCislo;
    private final int omezeniZKonfiguraku;

    public NahodaService(@Value("${app.nahoda.max}") int omezeniZKonfiguraku , Random randomCislo) {
        this.randomCislo = randomCislo;
        this.omezeniZKonfiguraku = omezeniZKonfiguraku;
    }

    int vratRandomCislo(){
        return randomCislo.nextInt(omezeniZKonfiguraku);
    }
}
