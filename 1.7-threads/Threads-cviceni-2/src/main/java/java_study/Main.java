package java_study;

public class Main {
    public static void main(String[] args) {



        Runnable ukol = () -> System.out.println(Thread.currentThread().getName() + " hotovo");
        Thread A = new Thread(ukol, "A");
        Thread B = new Thread(ukol, "B");

        A.start();
        
    }
}