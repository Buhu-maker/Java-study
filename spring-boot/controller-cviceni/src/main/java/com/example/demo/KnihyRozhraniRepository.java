package com.example.demo;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;


public interface KnihyRozhraniRepository extends JpaRepository<Kniha, Long> {

    boolean existsByNazevIgnoreCase(String nazev);
    List<Kniha> findByAutorIgnoreCase(String autor);
    Optional<Kniha> findFirstByOrderByRokAsc();
}
