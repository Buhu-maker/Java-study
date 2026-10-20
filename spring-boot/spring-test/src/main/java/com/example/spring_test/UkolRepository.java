package com.example.spring_test;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UkolRepository {

    public List<String> najdiVse(){
        return List.of("Koupit mléko", "Napsat cvičení");
    }

}
