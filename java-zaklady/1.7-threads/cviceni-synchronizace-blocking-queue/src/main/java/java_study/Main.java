package java_study;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>();

        // PRODUCER — vkládá čísla 1 až 10, pak pošle "poison pill" (-1)
        Runnable producer = () -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    queue.put(i);
                    System.out.println("Producer vložil: " + i);
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            try {
                queue.put(-1); // signál konce pro consumera
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        // CONSUMER — vybírá čísla, dokud nedostane -1
        Runnable consumer = () -> {
            while (true) {
                try {
                    int value = queue.take();
                    if (value == -1) {
                        System.out.println("Consumer: konec, ukončuji se.");
                        break;
                    }
                    System.out.println("Consumer vybral: " + value);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.submit(producer);
        executor.submit(consumer);

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS); // počká, až oba doběhnou (max 5s)

        System.out.println("Program skončil.");
    }
}