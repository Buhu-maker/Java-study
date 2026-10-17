package java_study;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {


        List<Integer> cisla = List.of(4, 8, 2, 6, 3);

        //tvorba 3 vláken
        ExecutorService executor = Executors.newFixedThreadPool(3);


        List<Future<Integer>> vyslednyList = new ArrayList<>();
        long time1 = System.currentTimeMillis();
           // cyklem se projedou čísla indexu a pr okaždý se provede "návratka! na executorovi
        for (int i = 0; i < cisla.size(); i++) {
                int index = i;
                Future<Integer> navratka = executor.submit(() -> {
                        Thread.sleep(500);
                        Integer vystup = cisla.get(index);
                        Integer mocnina = vystup * vystup;
                        return mocnina;
            });
                //přidání prvku do výsledného listu
                vyslednyList.add(navratka);
        }

        //cyklus pro získání prvků z listu
        try {
            for (Future<Integer> vysledek : vyslednyList) {
            Integer vypisovyVysledek = vysledek.get();
            System.out.println(vypisovyVysledek);
             }
        } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
        //ukončení práce executora a vypsání časového rozdílu -> jak dlouho program běžel
        executor.shutdown();
        long time2 = System.currentTimeMillis();
        System.out.println(time2 - time1 + " ms");
    }
}