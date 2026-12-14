package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.List;


//ŠABLONA TOHO CO MUSÍ TŘÍDY CO BUDOU TOHLE IMPLEMENTOVAT OBSAHOVAT

public interface UlozisteKnih {

    //METODA, KTERÁ POVOLUJE PŘÍDÁVÁNÍ VÍCE KNIH V JEDNOM ARGUMENTU DO KNIHOVNY pomocí pole --> KNIHOVNA.PRIDAT(K1,K2,Č1,Č2)
    void pridat(Kniha[] knizky);

    // METODA, KTERÁ MÁ NÁVRATOVÝ TYP PŘI ZAVOLÁNÍ V PODOBĚ LISTU
    List<Kniha> vsechnyKnihy();

    void odebratPodleIsbn(String isbn);
}
