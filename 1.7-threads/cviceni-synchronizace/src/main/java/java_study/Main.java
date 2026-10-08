package java_study;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        BankAccount ba = new BankAccount();
        Runnable vyber = () -> {
            ba.withdraw(60);
            ba.getBalance();
        };

        Thread a = new Thread(vyber);
        Thread b = new Thread(vyber);
        a.start();
        a.join();
        b.start();
        b.join();
        System.out.println();

        ConcurrentHashMap<Integer, Integer> hasmapa = new ConcurrentHashMap<>();
        hasmapa.put(1, 10);
        ThreadSafeCache thc = new ThreadSafeCache(hasmapa);
        thc.getOrCompute(2);
        System.out.println(thc.getCache());
        thc.getOrCompute(10);
        System.out.println(thc.getCache());
        thc.getOrCompute(2);
        System.out.println(thc.getCache());







    }
}