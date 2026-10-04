package java_study;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        Runnable u1 = () -> System.out.println("vlákno " + Thread.currentThread().getName() + " běží");
        Thread A = new Thread(u1, "A");
        Thread B = new Thread(u1, "B");
        Thread C = new Thread(u1, "C");
        A.start();
        B.start();
        C.start();

        new Thread(() -> System.out.println("Vlákno A běží: " + Thread.currentThread().getName()), "Vlákno-A").start();
        new Thread(() -> System.out.println("Vlákno B běží: " + Thread.currentThread().getName()), "Vlákno-B").start();
        new Thread(() -> System.out.println("Vlákno C běží: " + Thread.currentThread().getName()), "Vlákno-C").start();


    }
}