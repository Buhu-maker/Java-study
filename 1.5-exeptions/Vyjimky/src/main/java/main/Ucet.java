package main;

public class Ucet {

    //deklarace účtu a matoda pro výběr
    private double zustatek;

    public Ucet(double zustatek) {
        this.zustatek = zustatek;
    }

    public void vyber(double castka){
        try {
        if (castka <= 0){
            throw new IllegalArgumentException("částka musí být kladná");
        }
        if (castka > zustatek){
            throw new NedostatekProstredkuException(zustatek, castka);
        }
        zustatek -= castka;
    } catch (NedostatekProstredkuException e){
            System.out.println(e.getMessage());
            System.out.println("Chybí ti: " + e.getChybejiciCastka() + " kč");
        }
        catch (IllegalArgumentException e){
            System.out.println("nelze zadat nečíselnou nebo zápornou částku");
        }
    }
}
