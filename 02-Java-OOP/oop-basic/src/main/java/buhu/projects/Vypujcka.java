package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;

public class Vypujcka {

    private Kniha kniha;
    private String ctenar;
    private StavVypujcky stav;

    public Vypujcka(Kniha kniha, String ctenar) {
        setKniha(kniha);
        setCtenar(ctenar);
        this.stav = StavVypujcky.VOLNA;
    }

    public void pujcit(){
        if (stav == StavVypujcky.VOLNA){
            this.stav = StavVypujcky.VYPUJCENA;
            System.out.println("Kniha " + getKniha() + " je nyní vypůjčena");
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
        if (kniha == null){
            throw new IllegalArgumentException("název musí být vyplněný");
        }

        this.kniha = kniha;
    }

    public String getCtenar() {
        return ctenar;
    }

    public void setCtenar(String ctenar) {
        if (ctenar == null || ctenar.isEmpty()) {
            throw new IllegalArgumentException("čtenář musí být vyplněn");
        }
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
        return "Výpůjčka: " + kniha.getNazev() + ", čtenář: " + ctenar + ", stav: " + stav;
    }
}
