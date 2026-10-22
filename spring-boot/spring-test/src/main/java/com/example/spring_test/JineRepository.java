package com.example.spring_test;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository()
@Profile("dev")
public class JineRepository implements UkolRepository {

    @Override
    public List<String> najdiVse(){
        return List.of("jablko", "jine jablko");
    }
}
