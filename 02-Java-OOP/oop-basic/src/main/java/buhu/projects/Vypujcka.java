package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

public class Vypujcka {

    private Kniha kniha;
    private String ctenar;
    private StavVypujcky stav;

    public Vypujcka(Kniha kniha, String ctenar, StavVypujcky stav) {
        this.kniha = kniha;
        this.ctenar = ctenar;
        this.stav = StavVypujcky.VOLNA;
    }

    public void pujcit(){
        if (stav == StavVypujcky.VOLNA){
            this.stav = StavVypujcky.VYPUJCENA;
            System.out.println("Kniha " + getKniha() + "je nyní vypůjčena");
        } else {
            System.out.println("knihu nelze půjčit, je ve stavu: " + stav);
        }
    }

    public void vratit(){
        if (stav == StavVypujcky.VYPUJCENA){
            this.stav = StavVypujcky.VRACENA;
            System.out.println("Kniha " + getKniha() + " je vrácena");
        } else {
            System.out.println("kniha není vypůjčena a nelze jí vrátit");
        }
    }

    public Kniha getKniha() {
        return kniha;
    }

    public void setKniha(Kniha kniha) {
        this.kniha = kniha;
    }

    public String getCtenar() {
        return ctenar;
    }

    public void setCtenar(String ctenar) {
        this.ctenar = ctenar;
    }

    public StavVypujcky getStav() {
        return stav;
    }

    public void setStav(StavVypujcky stav) {
        this.stav = stav;
    }
}
