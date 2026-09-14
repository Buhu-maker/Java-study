package buhu.projects;


import buhu.projects.knihaAPotomci.Casopis;
import buhu.projects.knihaAPotomci.Kniha;
import buhu.projects.knihaAPotomci.TistenaKniha;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        final Scanner sc = new Scanner(System.in);
        Ctenar ctenar1 = new Ctenar("Jan");
        UlozisteKnih knihovna = new PametoveUlozisteKnih();
        Kniha kniha1 = new TistenaKniha(123, "1231231231", "1984", "George orwell");
        Kniha kniha2 = new TistenaKniha(123,"7777777779", "Pat a Mat", "john jestr");
        Kniha casopis1 = new Casopis(20,"1111111111","Abc", 31);

        SpravceVypujcek vypujckar = new SpravceVypujcek();
        SpravceKnihovny knihovnik = new SpravceKnihovny(knihovna);
        knihovnik.registrujKnihu(new Kniha[]{kniha1, kniha2, casopis1});
        knihovnik.registrujKnihu(new Kniha[]{new Casopis(123, "1231231131", "Opasek", 123)});
        //knihovnik.vypisVsechnyKnihy();
        knihovnik.vypisVsechnyKnihy();

        System.out.println();
        /// /
        List<Kniha> razeni = new ArrayList<>(knihovnik.vypisVsechnyKnihyKPujceni());
        Collections.sort(razeni);
        for (Kniha k : razeni) {
            System.out.println(k);}
        /// /




      // KnihovnaKonzole menu = new KnihovnaKonzole(knihovnik, vypujckar );
       //menu.spoustecMenu(ctenar1);









        }
    }
