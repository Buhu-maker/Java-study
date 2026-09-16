package buhu.projects;

import java.util.Objects;

public class Ctenar {

    private String jmeno;
    private int pocetPujcenychKnih;

    public Ctenar(String jmeno) {
        setJmeno(jmeno);
        this.pocetPujcenychKnih = 0;
    }

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        if (jmeno == null || jmeno.isEmpty()){
            throw new IllegalArgumentException("jmeno musí být vyplněno");
        }
        this.jmeno = jmeno;
    }

    public int getPocetPujcenychKnih() {
        return pocetPujcenychKnih;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ctenar ctenar = (Ctenar) o;
        return pocetPujcenychKnih == ctenar.pocetPujcenychKnih && Objects.equals(jmeno, ctenar.jmeno);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jmeno, pocetPujcenychKnih);
    }

    public void setPocetPujcenychKnih(int pocetPujcenychKnih) {
        this.pocetPujcenychKnih = pocetPujcenychKnih;
    }
}
