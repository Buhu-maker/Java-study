package buhu.projects;

public class Metody {

    public static void main(String[] args) {
        int vysledek = secti(7, 9);
        System.out.println(vysledek);

        pozdrav("Petr");
    }

    // metoda je TADY, na úrovni třídy, vedle main — ne uvnitř něj
    public static int secti(int a, int b) {
        return a + b;
    }

    public static void pozdrav(String jmeno) {
        System.out.println("Ahoj " + jmeno);
    }
}


