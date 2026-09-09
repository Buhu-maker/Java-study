package buhu.projects;
import com.sun.source.tree.IfTree;

import java.util.HashMap;
import java.util.*;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {


        //1)list + změna listu na set
       /* List<String> jmena = List.of("Petr", "Jana", "Karel", "Petr", "Eva");
        System.out.println(jmena);
        System.out.println(jmena.size());
        System.out.println(jmena.contains("Karel"));
        Set<String> setJmen = new HashSet<>(jmena);
        System.out.println(setJmen);
        System.out.println(setJmen.size());
*/



        //2)zadani: Pomocí Map<String, Integer> spočítej, kolikrát se každé slovo v listu vyskytuje (klasicky cyklem, bez streamů — ty budou až na řadě později). Výsledek vypiš.
       /* List<String> slova = List.of("java", "kotlin", "java", "python", "java", "kotlin");
        Map<String, Integer> mapa = new HashMap<>();
        for (String slovo : slova){
            if (!mapa.containsKey(slovo)){
                mapa.put(slovo, 1);

            } else {
                mapa.compute(slovo, (k, aktualni) -> aktualni + 1);
            }
        }
        System.out.println(mapa);*/




/*
       // 3)Cvičení 3 — TreeSet vs HashSet vs LinkedHashSet
        //Vytvoř tři kolekce (HashSet, LinkedHashSet, TreeSet) a nasyp do každé stejná čísla v tomto pořadí: 5, 1, 4, 1, 3, 2.
        //Vypiš obsah všech tří vedle sebe a napiš (komentářem v kódu), proč se pořadí liší mezi nimi.

        Set<Integer> a = new HashSet<>();
        Set<Integer> b = new LinkedHashSet<>();
        Set<Integer> c = new TreeSet<>();

        a.add(500);
        a.add(1);
        a.add(4);
        a.add(123);
        a.add(3);
        a.add(2);

        b.add(5);
        b.add(1);
        b.add(4);
        b.add(100);
        b.add(3);
        b.add(29);

        c.add(5);
        c.add(1);
        c.add(4);
        c.add(100);
        c.add(333);
        c.add(2);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        // vidím, že set neobsahuje duplicity
        // hashset není seřazený, nahodne poradi
        // linkedhashset take neni serazeny, bere poradi podle vkladani
        // treeset je seřazený vzestupně*/



       // Cvičení 4 — Comparable vs Comparator (tvořivější)
        // Máš jednoduchou třídu  Osoba s jmeno a vek).
        //         Naimplementuj Comparable, aby se objekty přirozeně řadily podle jednoho pole (např. věk).
        //         Napiš k tomu ještě samostatný Comparator, který řadí podle jiného pole (např. jména), a použij ho na List.sort(...) nebo Collections.sort(...).
        // Vytvoř list 3-4 instancí, vyzkoušej obě řazení a vypiš výsledky.



        List<Osoba> osoby = new ArrayList<>();
        osoby.add(new Osoba("Petr", 30));
        osoby.add(new Osoba("Jana", 22));
        osoby.add(new Osoba("Karel", 45));
        System.out.println(osoby);
        Collections.sort(osoby);
        System.out.println(osoby);
        osoby.sort(Comparator.comparing(Osoba::getJmeno));
        System.out.println(osoby);


    }
}