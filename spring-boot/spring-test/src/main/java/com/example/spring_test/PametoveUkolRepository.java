package com.example.spring_test;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class PametoveUkolRepository implements UkolRepository{

    @Override
    public List<String> najdiVse(){
        return List.of("Koupit mléko", "Napsat cvičení");
    }
}
