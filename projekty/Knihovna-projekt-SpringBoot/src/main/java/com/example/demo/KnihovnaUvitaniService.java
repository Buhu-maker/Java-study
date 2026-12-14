package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class KnihovnaUvitaniService {

    private String uvitani;

    public KnihovnaUvitaniService(AppProperties props) {
        this.uvitani = props.nazevKnihovny();
    }

    public String getUvitani() {
        return uvitani;
    }
}
