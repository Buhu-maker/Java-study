package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.List;
import java.util.Scanner;

public class KnihovnaKonzole {

    private final Scanner sc = new Scanner(System.in);

    private SpravceKnihovny spravce;

    public KnihovnaKonzole(SpravceKnihovny spravce) {
        this.spravce = spravce;
    }

    public void vypisSeznam(){
        List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
        for (int i = 0; i < knihy.size(); i++){
            System.out.println((i + 1) + ") " + knihy.get(i));

        }
        }
    }

