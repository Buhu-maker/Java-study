package buhu.projects;

import java.util.Objects;

public class TistenaKniha extends Kniha {

    protected String autor;

    public TistenaKniha(int pocetStran, String isbn, String autor) {
        super(pocetStran, isbn);
        setAutor(autor);

    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.isEmpty()) {
        throw new IllegalArgumentException("autor musí být vyplněn");
        }
        this.autor = autor;
    }

    @Override
        public String dobaPujceni(){
        return "Doba půjčení je 30 dní";
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TistenaKniha that)) return false;
        return Objects.equals(isbn, that.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    @Override
    public String toString() {
        return "Tištěná kniha: " + autor + ", " + pocetStran + " stran, ISBN: " + isbn + "\n" + dobaPujceni();
    }
}
