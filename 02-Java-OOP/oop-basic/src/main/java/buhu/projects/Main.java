package buhu.projects;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("zadej autora knihy: ");
        String knihaAutor = sc.nextLine();
        System.out.println("zadej počet stran: ");
        int knihaPocetStran = sc.nextInt();
        sc.nextLine();
        System.out.println("zadej isbn knihy");
        String isbnKnihy = sc.nextLine();
        
        Kniha prvniKniha = new TistenaKniha(knihaPocetStran, isbnKnihy, knihaAutor);
        System.out.println(prvniKniha);


        }
    }
