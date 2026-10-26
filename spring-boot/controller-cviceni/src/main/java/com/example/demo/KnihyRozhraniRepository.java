package com.example.demo;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KnihyRozhraniRepository {

    public List<Kniha> vratKnihy();
}
