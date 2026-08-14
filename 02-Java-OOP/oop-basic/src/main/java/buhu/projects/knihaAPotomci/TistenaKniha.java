package buhu.projects.knihaAPotomci;
import java.util.Objects;




/// ///////////////////////////////////////////////////////////////////////////////////
// NASTAVENÍ POTOMKA TŘÍDY KNIHA, KTERÝ DEFINUJE TIŠTĚNOU KNIHU A DEFINUJE PRÁZDNOU METODU DOBApUJCENI//
/// ///////////////////////////////////////////////////////////////////////////////////



public class TistenaKniha extends Kniha {

    private String autor;

    public TistenaKniha(int pocetStran, String isbn, String nazev, String autor) {
        super(pocetStran, isbn, nazev);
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
        return Objects.equals(getIsbn(), that.getIsbn());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIsbn());
    }

    @Override
    public String toString() {
        return "Tištěná kniha: " + getNazev() + " Autor: " + getAutor() + ", " + getPocetStran() + " stran, ISBN: " + getIsbn() + "\n" + dobaPujceni();
    }
}
