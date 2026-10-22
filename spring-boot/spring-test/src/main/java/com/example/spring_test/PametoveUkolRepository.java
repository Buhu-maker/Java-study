package com.example.spring_test;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("prod")
public class PametoveUkolRepository implements UkolRepository{

    @Override
    public List<String> najdiVse(){
        return List.of("Koupit mléko", "Napsat cvičení");
    }
}
