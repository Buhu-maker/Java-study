package com.example.demo;

import org.springframework.stereotype.Repository;

import java.util.List;


public interface KnihyRozhraniRepository {

     List<Kniha> vratKnihy();
     void pridejKnihu(Kniha kniha);
}
