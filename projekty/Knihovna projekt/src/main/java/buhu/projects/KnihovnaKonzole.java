package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class KnihovnaKonzole {

    private final Scanner sc = new Scanner(System.in);

    private SpravceKnihovny spravce;
    private SpravceVypujcek spravceV;

    public KnihovnaKonzole(SpravceKnihovny spravce, SpravceVypujcek spravceV) {
        this.spravce = spravce;
        this.spravceV = spravceV;
    }

    //pomoci cyklu vypise seznam všech knih
    public List<Kniha> vypisSeznam(){
        List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
        List<Vypujcka> v1 = spravceV.vsechnyVypujcky();
        return knihy.stream()
                .sorted()
                .filter(kn -> v1.stream()
                        .filter(p -> p.getKniha().equals(kn))
                        .noneMatch(v -> v.getStav() == StavVypujcky.VYPUJCENA))
                .collect(Collectors.toList());

        }

        //uživatel si podle cisla vybere knihu ze seznamu
    public Kniha vyberKnihuZeSeznamu(){
            System.out.println("vyber si knihu ze seznamu co chces pujcit");
            List<Kniha> knihy = vypisSeznam();
            int vyber = sc.nextInt() - 1;
            return knihy.get(vyber);
        }

     public Vypujcka realnePujceni(Ctenar objektCtenar){
        Vypujcka v1 = new Vypujcka(vyberKnihuZeSeznamu(), objektCtenar);
                spravceV.pujcitKnihu(v1);
                return v1;
    }

    public void realneVraceni(Kniha kniha, Ctenar objektCtenar){
        List<Vypujcka> pujcene = seznamPujcenych(objektCtenar);
        Optional<Vypujcka> odfiltrovanPujcene = pujcene.stream().filter(v -> v.getKniha().equals(kniha)).findFirst();
        if (odfiltrovanPujcene.isEmpty()){
            System.out.println("není v seznamu a nemuzu jí vrátit");

        } else {
            Vypujcka v = odfiltrovanPujcene.get();
            v.vratit();
        }
    }
    public List<Vypujcka> seznamPujcenych(Ctenar objektCtenar){
        List<Vypujcka> streamer = spravceV.vsechnyVypujcky();
        return streamer.stream()
                .filter(j -> j.getStav() == StavVypujcky.VYPUJCENA)
                .filter(k -> k.getCtenar().equals(objektCtenar))
                .collect(Collectors.toList());

    }
    public void spoustecMenu(Ctenar objektCtenar) {

        System.out.println("""
                === Knihovní menu ===
                1) Zobrazit seznam všech knih
                2) Půjčit si knihu
                3) Zobrazit moje půjčené knihy
                4) Odeber knihu podle isbn
                5) konec
                Vyber možnost:""");
        int volba;
        do {
            volba = sc.nextInt();
            sc.nextLine();
            switch(volba){
             case 1 -> {
                 List<Kniha> seznamVolnych = vypisSeznam();
                 for (int i = 0; i < seznamVolnych.toArray().length; i++){
                     System.out.println((i + 1) + ") " + seznamVolnych.get(i));

                 }
             }

             case 2 -> realnePujceni(objektCtenar);
             case 3 -> {
                 List<Vypujcka> knihy = seznamPujcenych(objektCtenar);
                 for (Vypujcka VKniha : knihy) {
                     System.out.println(VKniha);

                 }
                }
             case 4 -> {
                 String odmazVstup = sc.nextLine();
                 spravce.odeberKnihu(odmazVstup);
                 System.out.println("kniha smazána");
                }
             case 5 -> System.out.println("konec");



            }
        } while (volba != 5);
    }
}






