package com.example.spring_test;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class NahodaService {

    private final Random randomCislo;
    private final int max;

    public NahodaService(AppProperties props , Random randomCislo) {
        this.randomCislo = randomCislo;
        this.max = props.nahoda().max();
    }

    int vratRandomCislo(){
        return randomCislo.nextInt(max);
    }
}
