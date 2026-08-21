package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class KnihovnaKonzole {

    private final Scanner sc = new Scanner(System.in);

    private SpravceKnihovny spravce;
    private SpravceVypujcek spravceV;

    public KnihovnaKonzole(SpravceKnihovny spravce, SpravceVypujcek spravceV) {
        this.spravce = spravce;
        this.spravceV = spravceV;
    }

    public void vypisSeznam(){
        List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
        for (int i = 0; i < knihy.size(); i++){
            System.out.println((i + 1) + ") " + knihy.get(i));

        }
        }
    public Kniha vyberKnihuZeSeznamu(){
            System.out.println("vyber si knihu ze seznamu co chces pujcit");
            int vyber = sc.nextInt() - 1;
            List<Kniha> knihy = spravce.vypisVsechnyKnihyKPujceni();
            return knihy.get(vyber);
        }

     public Vypujcka realnePujceni(Ctenar c1){
        Vypujcka v1 = new Vypujcka(vyberKnihuZeSeznamu(), c1);
                spravceV.pujcitKnihu(v1);
                return v1;
    }
    public List<Vypujcka> seznamPujcenych(Ctenar c1){
        List<Vypujcka> streamer= spravceV.vsechnyVypujcky();
        streamer.stream().filter(j -> j.getStav() == StavVypujcky.VYPUJCENA).filter(Predicate.isEqual(c1)).forEach(System.out::println);
        return streamer;
    }

            }






