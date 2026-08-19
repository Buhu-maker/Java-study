package buhu.projects;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //pole
        String[] nazevUkolu = new String[10];
        boolean[] stav = new boolean[10];

        //menu výběru
        //použítí do-while,, aby se menu vypsalo alespon jednou
        // použití try-catch pro ošetření neplatného vstupu v podobě stringu, protože na vstupu se očekává int
        Scanner sc = new Scanner(System.in);
        int volba = 0;
        do {
            System.out.println("\nvyber možnost:\n1) přidat úkol\n2) vypiš všechny úkoly\n3) vypiš nehotove ukoly\n4) označ úkol jako hotový\n5) smaž úkol\n6) konec\n");
            try {
                volba = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Zadej platné číslo!");
                sc.nextLine();
                continue;
            }
            switch (volba) {
                case 1 -> {
                    pridatUkol(nazevUkolu, stav, sc);
                }
                case 2 -> {
                    vypisUkoly(nazevUkolu, stav);
                }
                case 3 -> {
                    nehotovyUkol(nazevUkolu, stav);
                }
                case 4 -> {
                    oznacitHotovy(nazevUkolu, stav, sc);
                }
                case 5 -> {
                    smazatUkol(nazevUkolu, stav, sc);
                }
                case 6 -> System.out.println("konec programu");
                default -> System.out.println("zadej platnou volbu");
            }

        } while (volba != 6);


    }

    //metoda pro přidání úkolu
    //zadá se název a pak se projede cyklem pole a název se zapíše na první index který není null
    static void pridatUkol(String[] nazevUkolu, boolean[] stav, Scanner sc) {
        String jmenoUkolu = sc.nextLine();

        for (int i = 0; i < nazevUkolu.length; i++) {
            if (nazevUkolu[i] == null) {
                nazevUkolu[i] = jmenoUkolu;
                stav[i] = false;
                return;
            }
        }
        System.out.println("kapacita úkolů je plná, bude to chtít rozšířit pole");
    }
    //metoda pr ovypis vsech ukolu a jejich stavů
    // projede se pole for loopem a vypíšou se všechny obsazené indexy s hodnotami
    static void vypisUkoly(String[] nazevUkolu, boolean[] stav) {
        for (int j = 0; j < nazevUkolu.length; j++)
            if (nazevUkolu[j] != null) {
                System.out.println(nazevUkolu[j] + " - " + (stav[j] ? "hotový" : "nehotový"));
            }
    }
    // výpis pouze nehotových úkolu
     // projede se for loopem pole a vypíšou se pouze non null prvky a prvky c omají stav=false
    static void nehotovyUkol(String[] nazevUkolu, boolean[] stav) {
        for (int k = 0; k < nazevUkolu.length; k++) {
            if (!stav[k] && nazevUkolu[k] != null) {
                System.out.println(nazevUkolu[k] + " - " + (stav[k] ? "hotový" : "nehotový"));
            }
        }
    }
    //označení již pridaného ukolu jako hotový
    // try-catch pro osetreni neplatného vstupu
    // metoda vypíše všechny prvky pole a uživatel vybere číslem ten která chce označit jako hotový
    static void oznacitHotovy(String[] nazevUkolu, boolean[] stav, Scanner sc) {
        vypisUkoly(nazevUkolu, stav);
        System.out.println("vyber úkol, který chceš označit jako hotový");
        try {
        int oznaceniHotoveho = sc.nextInt() - 1;
        sc.nextLine();

            if (oznaceniHotoveho < nazevUkolu.length && nazevUkolu[oznaceniHotoveho] != null) {
                stav[oznaceniHotoveho] = true;
            } else {
                System.out.println("neplatné číslo");
            }


        } catch (InputMismatchException e) {
            System.out.println("Zadej platné číslo!");
            sc.nextLine();
        }
    }

    // smazání úkolu
    // NEJTEŽŠÍ ČÁST TOHOTO CVIČENÍ
    // uživatel dostane výpis všech úkolů a vybere podle čísla, který chce smazat
    // vstup ošetřen pomocí try-catch
    // po zadání čísla úkolu se úkol ve skutečnosti nemaže, ale přepíse se prvky, které po něm následují --> všechny prvky se posunou o jeden index doleva(i-1)
    // u bacis polí je tohle vhodnější, později bude nahrazeno arraylitem, co má .remove(i) -> jednodušší
    static void smazatUkol(String[] nazevUkolu, boolean[] stav, Scanner sc) {
        vypisUkoly(nazevUkolu, stav);
        System.out.println("vyber úkol, který chceš smazat");
        try {
        int smazaniUkolu = sc.nextInt() - 1;
            sc.nextLine();
            if (smazaniUkolu < nazevUkolu.length && nazevUkolu[smazaniUkolu] != null) {
                for (int i = smazaniUkolu; i < nazevUkolu.length - 1; i++) {
                    nazevUkolu[i] = nazevUkolu[i + 1];
                    stav[i] = stav[i + 1];
                }
                nazevUkolu[nazevUkolu.length - 1] = null;
                stav[nazevUkolu.length - 1] = false;
            } else {
                System.out.println("neplatné číslo");
            }
            } catch(InputMismatchException e){
                System.out.println("Zadej platné číslo!");
                sc.nextLine();
            }
        }
    }
