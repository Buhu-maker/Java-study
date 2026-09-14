package buhu.projects.knihaAPotomci;


/// ///////////////////////////////////////////////////////////////////////////////////
// NASTAVENÍ TOHO, CO MUSÍ KAŽDÁ KNIHA A JEJÍ POTOMCI OBSAHOVAT ZA PROMĚNNÉ A METODY //
/// ///////////////////////////////////////////////////////////////////////////////////


public abstract class Kniha implements Comparable<Kniha> {

    private String nazev;
    private int pocetStran;
    private String isbn;

    public abstract String dobaPujceni();

    public Kniha(int pocetStran, String isbn, String nazev) {
        setPocetStran(pocetStran);
        setIsbn(isbn);
        setNazev(nazev);
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        if (nazev == null || nazev.isEmpty()){
            throw new IllegalArgumentException("název musí být vyplněný");
        }
        this.nazev = nazev;
    }

    public int getPocetStran() {
        return pocetStran;
    }

    public void setPocetStran(int pocetStran) {
        if (pocetStran < 0) {
            throw new IllegalArgumentException("kniha nemůže mít počet stran menší jak 0");
        }

        this.pocetStran = pocetStran;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        int delkaIsbn = 10;
        if (isbn == null || isbn.length() != delkaIsbn) {
            throw new IllegalArgumentException("ISBN musí být " + delkaIsbn + " znaků dlouhé");
        }
        this.isbn = isbn;
    }

    @Override
    public int compareTo(Kniha kniha){
        return this.nazev.compareTo(kniha.getNazev());
    }
}

