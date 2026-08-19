package buhu.projects;


import buhu.projects.knihaAPotomci.Casopis;
import buhu.projects.knihaAPotomci.Kniha;
import buhu.projects.knihaAPotomci.TistenaKniha;

public class Main {
    public static void main(String[] args) {


        Ctenar ctenar1 = new Ctenar("Jan");
        UlozisteKnih knihovna = new PametoveUlozisteKnih();
        Kniha kniha1 = new TistenaKniha(123, "1231231231", "1984", "George orwell");
        Kniha kniha2 = new TistenaKniha(123,"7777777779", "Pat a Mat", "john jestr");
        Kniha casopis1 = new Casopis(20,"1111111111","abc", 31);


        SpravceKnihovny knihovnik = new SpravceKnihovny(knihovna);
        knihovnik.registrujKnihu(new Kniha[]{kniha1, kniha2, casopis1});
        knihovnik.registrujKnihu(new Kniha[]{new Casopis(123, "1231231231", "opasek", 123)});
        knihovnik.vypisVsechnyKnihy();


        System.out.println();
        System.out.println();
        Vypujcka v = new Vypujcka(kniha1, ctenar1);
        SpravceVypujcek spravce = new SpravceVypujcek();
        spravce.pujcitKnihu(v);
        spravce.pridatKnihu(v);
        System.out.println(v);

        spravce.vratitKnihu(v);
        System.out.println(v);



        }
    }
