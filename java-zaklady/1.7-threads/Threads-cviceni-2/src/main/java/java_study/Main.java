package java_study;

public class Main {
    public static void main(String[] args) throws InterruptedException {

       Thread a = new Thread(() -> {
           try {
               Thread.sleep(20000);
               System.out.println("A hotovo");
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       });
       Thread b = new Thread(() ->{
           try {
               Thread.sleep(500);
               System.out.println("B hotovo");
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       });

       a.start();
       b.start();
       a.join();
        System.out.println("hlavní vlákno");



    }
}