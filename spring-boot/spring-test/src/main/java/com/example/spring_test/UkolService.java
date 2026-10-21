package com.example.spring_test;


import org.springframework.stereotype.Service;

@Service
public class UkolService {


    private final UkolRepository repo;

    public UkolService(UkolRepository repo) {
        this.repo = repo;
    }

    public UkolRepository getRepo() {
        return repo;
    }

    int pocetUkolu(){
        return repo.najdiVse().size();
    }
}
