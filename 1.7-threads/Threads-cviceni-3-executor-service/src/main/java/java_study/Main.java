package java_study;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {


        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.execute(() -> System.out.println("první úkol " + Thread.currentThread().getName()));
        executor.execute(() -> System.out.println("druhy úkol " + Thread.currentThread().getName()));

        Future<String> a = executor.submit(() -> "prvni submit");
        Future<String> b = executor.submit(() -> "druhy submit");

        executor.shutdown();

        String vysA;
        try{
            vysA = a.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        String vysB;
        try {
            vysB = b.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(vysA);
        System.out.println(vysB);

    }
}