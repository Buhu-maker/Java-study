package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.ArrayList;
import java.util.List;

public class SpravceKnihovny {

    private UlozisteKnih uloziste;

    public SpravceKnihovny(UlozisteKnih ulozisteKnih){
        this.uloziste = ulozisteKnih;
    }

    public void registrujKnihu(Kniha[] kniha){
        uloziste.pridat(kniha);
    }

    public void vypisVsechnyKnihy(){
        for (Kniha k : uloziste.vsechnyKnihy()){
            System.out.println(k);
        }
    }

    public List<Kniha> vypisVsechnyKnihyKPujceni(){
        List<Kniha> seznam = uloziste.vsechnyKnihy();
        return seznam;
    }

    public void odeberKnihu(String isbn){
        uloziste.odebratPodleIsbn(isbn);
    }




}
