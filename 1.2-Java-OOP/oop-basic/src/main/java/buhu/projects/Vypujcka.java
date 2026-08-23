package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

public class Vypujcka {

    private Kniha kniha;
    private Ctenar ctenar;
    private StavVypujcky stav;

    public Vypujcka(Kniha kniha, Ctenar ctenar) {
        setKniha(kniha);
        this.stav = StavVypujcky.VOLNA;
        this.ctenar = ctenar;
    }

    public void pujcit(){
        if (stav == StavVypujcky.VOLNA){
            this.stav = StavVypujcky.VYPUJCENA;
            ctenar.setPocetPujcenychKnih(ctenar.getPocetPujcenychKnih() + 1);
            System.out.println("Kniha " + kniha.getNazev() + " je nyní vypůjčena\nČtenář " + ctenar.getJmeno() + " má půjčeno tolik knih: " + ctenar.getPocetPujcenychKnih());

        } else {
            System.out.println("knihu nelze půjčit, je ve stavu: " + stav);
        }
    }

    public void vratit(){
        if (stav == StavVypujcky.VYPUJCENA){
            this.stav = StavVypujcky.VRACENA;
            ctenar.setPocetPujcenychKnih(ctenar.getPocetPujcenychKnih() - 1);
            System.out.println("Kniha " + getKniha() + " je vrácena");
        } else {
            System.out.println("kniha není vypůjčena a nelze jí vrátit");
        }
    }

    public Kniha getKniha() {
        return kniha;
    }

    public void setKniha(Kniha kniha) {
        if (kniha == null){
            throw new IllegalArgumentException("název musí být vyplněný");
        }

        this.kniha = kniha;
    }

    public Ctenar getCtenar() {
        return ctenar;
    }

    public void setCtenar(Ctenar ctenar) {
        this.ctenar = ctenar;
    }

    public StavVypujcky getStav() {
        return stav;
    }

    public void setStav(StavVypujcky stav) {
        this.stav = stav;
    }

    @Override
    public String toString() {
        return "Výpůjčka: " + kniha.getNazev() + ", čtenář: " + ctenar.getJmeno() + ", stav: " + stav + ", počet knih čtenáře: " + ctenar.getPocetPujcenychKnih();
    }
}
