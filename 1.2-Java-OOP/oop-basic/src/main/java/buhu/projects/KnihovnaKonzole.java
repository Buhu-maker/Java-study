package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.List;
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
    public void vypisSeznam(){
        List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
        for (int i = 0; i < knihy.size(); i++){
            System.out.println((i + 1) + ") " + knihy.get(i));

        }
        }

        //uživatel si podle cisla vybere knihu ze seznamu
    public Kniha vyberKnihuZeSeznamu(){
            System.out.println("vyber si knihu ze seznamu co chces pujcit");
            int vyber = sc.nextInt() - 1;
            List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
            return knihy.get(vyber);
        }

     public Vypujcka realnePujceni(Ctenar objektCtenar){
        Vypujcka v1 = new Vypujcka(vyberKnihuZeSeznamu(), objektCtenar);
                spravceV.pujcitKnihu(v1);
                return v1;
    }
    public List<Vypujcka> seznamPujcenych(Ctenar objektCtenar){
        List<Vypujcka> streamer = spravceV.vsechnyVypujcky();
        return streamer.stream()
                .filter(j -> j.getStav() == StavVypujcky.VYPUJCENA)
                .filter(k -> k.getCtenar().equals(objektCtenar))
                .collect(Collectors.toList());
    }
    public void spoustecMenu(){
    int pocet = 0;
    do{
        System.out.println("11");
        pocet++;
    } while (pocet < 1);
}




            }






