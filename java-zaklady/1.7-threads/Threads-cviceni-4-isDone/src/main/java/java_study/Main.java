package java_study;

import java.util.Random;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {

        //tvorba random cisla
        Random random = new Random();
        int randomCislo = random.nextInt(100);

        //callable na vraceni random cisla
        Callable<Integer> vratLibovolneCislo = () -> {
            try {
                Thread.sleep(2000);
                return randomCislo;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        //executor na provedení příkazu
        ExecutorService executor = Executors.newFixedThreadPool(1);
        Future<Integer> vratka = executor.submit(vratLibovolneCislo);
        System.out.println(vratka.isDone());

        //uspání vlákna
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(vratka.isDone());

        //vypsani vysledku až po tom co se vlakno probudilo
        try {
            Integer vysledek = vratka.get();
            System.out.println(vysledek);
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
        //zastavení vlákna
        executor.shutdown();
    }
}