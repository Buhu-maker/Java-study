package buhu.projects;

public class Casopis extends Kniha {

    protected int cisloVydani;

    public Casopis(int pocetStran, String isbn, int cisloVydani) {
        super(pocetStran, isbn);
        setCisloVydani(cisloVydani);
    }

    public int getCisloVydani() {
        return cisloVydani;
    }

    public void setCisloVydani(int cisloVydani) {
        if (cisloVydani < 0){
            throw new IllegalArgumentException("časopis musí obsahovat číslo vydání");
        }
        this.cisloVydani = cisloVydani;
    }

    @Override
    public String dobaPujceni(){
        return "doba půjčení je 14 dní";
    }
}
