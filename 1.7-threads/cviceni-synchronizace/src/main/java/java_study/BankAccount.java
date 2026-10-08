package java_study;

public class BankAccount {
    private int balance = 100;
    private final  Object lock = new Object();

    public BankAccount() {

    }

    public void withdraw(int amount) {
        synchronized (lock) {if (balance >= amount) {
            balance -= amount;
            System.out.println("výběr: " + amount + " na účtu zbývá po výběru: " + getBalance());
        } else {
            System.out.println("nedostatek peněz, zůstatek je: " + getBalance());
        }}
    }

    public int getBalance() {
        return balance;
    }
}
