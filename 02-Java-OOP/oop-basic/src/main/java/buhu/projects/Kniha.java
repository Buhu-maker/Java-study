package buhu.projects;

public abstract class Kniha {


    protected int pocetStran;
    protected String isbn;
    private int delkaIsbn = 10;

    public abstract String dobaPujceni();

    public Kniha(int pocetStran, String isbn) {
        setPocetStran(pocetStran);
        setIsbn(isbn);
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
        if (isbn.length() != delkaIsbn) {
            throw new IllegalArgumentException("ISBN musí být " + delkaIsbn + " znaků dlouhé");
        }
        this.isbn = isbn;
    }
}

