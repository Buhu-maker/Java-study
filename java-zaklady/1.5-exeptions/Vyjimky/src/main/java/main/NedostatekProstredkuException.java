package main;

public class NedostatekProstredkuException extends RuntimeException{


    //trida slouží pro vyhazování výjimky pokud je na účtu málo peněz

   private final double chybejiciCastka;

    public NedostatekProstredkuException(double zustatek, double pozadovano) {
        super("Nedostatek prostředků!  zustatek: " + zustatek + ", pozadovano: " + pozadovano);
        this.chybejiciCastka = pozadovano - zustatek;
    }


    public double getChybejiciCastka() {
        return chybejiciCastka;
    }
}
