package buhu.projects;

public class Osoba {


    private String jmenoOsoby;
    private int vekOsoby;

    public Osoba(String jmenoOsoby, int vekOsoby) {
        setJmenoOsoby(jmenoOsoby);
        setVekOsoby(vekOsoby);
    }

    public String getJmenoOsoby() {
        return jmenoOsoby;
    }

    public void setJmenoOsoby(String jmenoOsoby) {
        if (jmenoOsoby == null || jmenoOsoby.isEmpty()){
            throw new IllegalArgumentException("Jmeno nesmi být prázdné");
        }
        this.jmenoOsoby = jmenoOsoby;
    }

    public int getVekOsoby() {
        return vekOsoby;
    }

    public void setVekOsoby(int vekOsoby) {
        if (vekOsoby < 0){
            throw new IllegalArgumentException("věk nemůže být záporný");
        }
        this.vekOsoby = vekOsoby;
    }
}
