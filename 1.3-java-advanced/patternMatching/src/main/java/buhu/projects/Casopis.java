package buhu.projects;

public class Casopis extends Kniha {
    private int cisloVydani;

    public Casopis(String name, int pages, int cisloVydani) {
        super(name, pages);
        this.cisloVydani = cisloVydani;
    }

    public int getCisloVydani() {
        return cisloVydani;
    }

    public void setCisloVydani(int cisloVydani) {
        this.cisloVydani = cisloVydani;
    }
}
