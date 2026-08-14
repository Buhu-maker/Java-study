package buhu.projects.knihaAPotomci;



/// ///////////////////////////////////////////////////////////////////////////////////
// NASTAVENÍ POTOMKA TŘÍDY KNIHA, KTERÝ DEFINUJE ČASOPIS A DEFINUJE PRÁZDNOU METODU DOBApUJCENI//
/// ///////////////////////////////////////////////////////////////////////////////////



public class Casopis extends Kniha {

    private int cisloVydani;

    public Casopis(int pocetStran, String isbn, String nazev, int cisloVydani) {
        super(pocetStran, isbn, nazev);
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

    @Override
    public String toString() {
         return "Časopis: "  + getNazev() + ", " + ", číslo vydání: " + cisloVydani + ", " + getPocetStran() + " stran, ISBN: " + getIsbn() + "\n" + dobaPujceni();
    }
    }

