package buhu.projects;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //pole
        String[] nazevUkolu = new String[10];
        boolean[] stav = new boolean[10];

        //menu výběru
        Scanner sc = new Scanner(System.in);
        int volba;
        do {
            volba = sc.nextInt();
            switch (volba) {
                case 1 -> {
                    System.out.println("1 běží");
                    pridatUkol(nazevUkolu, stav);
                }
                case 2 -> {
                    System.out.println("2 běží");
                    vypisUkoly(nazevUkolu, stav);
                }
                case 3 -> {
                    System.out.println("3 běží");
                    oznacitHotovy(nazevUkolu, stav);
                }
                case 4 -> {
                    System.out.println("4 běží");
                    smazatUkol(nazevUkolu, stav);
                }
                case 5 -> System.out.println("konec programu");
                default -> System.out.println("zadej platnou volbu");
            }

        } while (volba != 5);


    }

    static void pridatUkol(String[] nazevUkolu, boolean[] stav) {
        Scanner sc = new Scanner(System.in);
        String jmenoUkolu = sc.nextLine();

        for (int i = 0; i < nazevUkolu.length; i++){
            if (nazevUkolu[i] == null){
                nazevUkolu[1] = jmenoUkolu;
                stav[1] = false;
                return;
            }
        }
        System.out.println("kapacita úkolů je plná, bude to chtít rozšířit pole");
    }

    static void vypisUkoly(String[] nazevUkolu, boolean[] stav) {
        System.out.println(nazevUkolu[0] + stav[0]);
    }

    static void oznacitHotovy(String[] nazevUkolu, boolean[] stav) {
    }


    static void smazatUkol(String[] nazevUkolu, boolean[] stav) {
    }
}