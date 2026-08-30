package buhu.projects;

public class Main{
    public static void main(String[] args) {


        Kniha k1 = new TisKniha("petr pan", 120, "Arbes Stones");
        Kniha c1 = new Casopis("qqq", 20, 12);
        //instanceOf
        if (k1 instanceof TisKniha){
            TisKniha tk = (TisKniha) k1;
            System.out.println(tk.getAutor());
        }
        // pattern matching -> provede to stejné, ale kratší zápis
        //proměnná se vytváří rovnou v podmínce IFu
        if (k1 instanceof TisKniha tkk){
            System.out.println(tkk.getAutor());
        }


        String popis = switch (k1) {
            case TisKniha tk -> "Tištěná kniha od " + tk.getAutor();
            case Casopis c -> "Časopis č. " + c.getCisloVydani();
            default -> "Neznámý typ knihy";
        };
        System.out.println(popis);



    }
}