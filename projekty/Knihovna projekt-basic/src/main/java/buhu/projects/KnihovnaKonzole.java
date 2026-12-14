package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.InputMismatchException;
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
    public List<Kniha> vytvorSeznam(){
        List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
        List<Vypujcka> v1 = spravceV.vsechnyVypujcky();
        return knihy.stream()
                .sorted()
                .filter(kn -> v1.stream()
                        .filter(p -> p.getKniha().equals(kn))
                        .noneMatch(v -> v.getStav() == StavVypujcky.VYPUJCENA))
                .collect(Collectors.toList());

        }

    public void vypisSeznam() {
        List<Kniha> seznamVolnych = vytvorSeznam();
        for (int i = 0; i < seznamVolnych.toArray().length; i++) {
            System.out.println((i + 1) + ") " + seznamVolnych.get(i));
        }
    }



        //uživatel si podle cisla vybere knihu ze seznamu
    public Kniha vyberKnihuZeSeznamu(){

        while(true){
        try {
            System.out.println("vyber si knihu ze seznamu co chces pujcit");
            vypisSeznam();
            List<Kniha> knihy = vytvorSeznam();
            int vyber = sc.nextInt() - 1;
            return knihy.get(vyber);
        } catch (InputMismatchException | IndexOutOfBoundsException e) {
            System.out.println("neplatná volba, zkus to znovu");
            sc.nextLine();

        }
        }}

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

    public List<Vypujcka> vypisPujcene(Ctenar objektCtenar) {
        List<Vypujcka> knihy = seznamPujcenych(objektCtenar);
        for (int i = 0; i < knihy.size(); i++) {
            System.out.println((i + 1) + ") " + knihy.get(i) + "\nPočet knih čtenáře: " + objektCtenar.getPocetPujcenychKnih());
        }

        return knihy;
    }

    public void spoustecMenu(Ctenar objektCtenar) {

        int volba;
        do {
            System.out.println("""
                === Knihovní menu ===
                1) Zobrazit seznam všech knih
                2) Půjčit si knihu
                3) Zobrazit moje půjčené knihy
                4) Vrat knihu
                5) Odeber knihu podle isbn
                6) konec
                Vyber možnost:""");
            volba = sc.nextInt();
            sc.nextLine();
            switch(volba){

             case 1 -> vypisSeznam();

             case 2 -> {

                 realnePujceni(objektCtenar);
             }
             case 3 -> vypisPujcene(objektCtenar);
             case 4 -> {
                 System.out.println("Vyber knihu oc chceš vrátit: ");
                 List<Vypujcka> vraceni = vypisPujcene(objektCtenar);
                 int vyberVracene = sc.nextInt() - 1;
                 sc.nextLine();
                 Vypujcka vratka = vraceni.get(vyberVracene);
                 realneVraceni(vratka.getKniha(), objektCtenar);
                 System.out.println("Čtenář " + objektCtenar.getJmeno() + " má půjčeno tolik knih: " + objektCtenar.getPocetPujcenychKnih());
             }
             case 5 -> {
                 String odmazVstup = sc.nextLine();
                 spravce.odeberKnihu(odmazVstup);
                 System.out.println("kniha smazána");
                }
             case 6 -> System.out.println("konec");

            }
        } while (volba != 6);
    }
}






