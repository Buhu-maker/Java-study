package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optional<Autor> findByJmenoIgnoreCase(String jmeno);

    //testing select - ke smazání
    @Query("select a from Autor a left join fetch a.knihy")
    List<Autor> findAllSKnihami();

}
