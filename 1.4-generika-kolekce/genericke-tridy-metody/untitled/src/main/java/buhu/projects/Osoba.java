package buhu.projects;

import java.util.Comparator;

public class Osoba implements Comparable<Osoba> {

    private String jmeno;
    private int vek;

    public Osoba(String jmeno, int vek) {
        this.jmeno = jmeno;
        this.vek = vek;
    }

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public int getVek() {
        return vek;
    }

    public void setVek(int vek) {
        this.vek = vek;
    }

    @Override
    public int compareTo(Osoba jina) {
        return Integer.compare(this.vek, jina.vek);
    }


    public static final Comparator<Osoba> podleJmena = Comparator.comparing(Osoba::getJmeno);


    @Override
    public String toString(){
        return jmeno + " " + vek;
    }
    }


