package buhu.projects;

public class TisKniha extends Kniha {

    private String autor;

    public TisKniha(String name, int pages, String autor) {
        super(name, pages);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
