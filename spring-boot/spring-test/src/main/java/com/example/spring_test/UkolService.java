package com.example.spring_test;


import org.springframework.stereotype.Service;

@Service
public class UkolService {


    public UkolRepository repo = new UkolRepository();
    int pocetUkolu(){
        return repo.najdiVse().size();
    }
}
