package buhu.projects;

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

    public void setPocetPujcenychKnih(int pocetPujcenychKnih) {
        this.pocetPujcenychKnih = pocetPujcenychKnih;
    }
}
