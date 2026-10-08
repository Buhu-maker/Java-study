package java_study;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);
        Random randonCislo = new Random();

        //vrácení jednoho random čísla -> proměnná se jen vypíše a nikam se neuloží
        CompletableFuture.supplyAsync(() -> randonCislo.nextInt(1000), executor)
                .thenApplyAsync(cislo -> cislo * 2, executor)
                .thenAcceptAsync(vysledek -> System.out.println(vysledek + " " + Thread.currentThread().getName()), executor)
                .join();


        //vrácení random čísla na promennou, kterou si pak muz uclaimnout a dále s ní pracovat
        CompletableFuture<Integer> vysledek1 = CompletableFuture.supplyAsync(() ->
            randonCislo.nextInt(100), executor)
                .thenApplyAsync(cislo -> cislo * 2);
        //vrácení random čísla na promennou, kterou si pak muz uclaimnout a dále s ní pracovat
        CompletableFuture<Integer> vysledek2 = CompletableFuture.supplyAsync(() ->
                        randonCislo.nextInt(100), executor)
                .thenApplyAsync(cislo -> cislo * 3);

        //claimnutí random čísel z CompletableFuture na Integer proměnnou
        Integer claimVysledkuDoPromenne1 = vysledek1.join();
        System.out.println(claimVysledkuDoPromenne1);
        Integer claimVysledkuDoPromenne2 = vysledek2.join();
        System.out.println(claimVysledkuDoPromenne2);

        //vypnutí executoru a výpis jeho konce práce
        executor.shutdown();
        System.out.println("konec práce executoru");
    }
}