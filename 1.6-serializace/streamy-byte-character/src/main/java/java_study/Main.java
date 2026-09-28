package java_study;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args) {
        String textak = "src/main/java/java_study/testk.txt";
        String druhy =  "src/main/java/java_study/druhy.txt";
        System.out.println(spocitejZnaky(textak));
        System.out.println(spocitejRadky(textak));
        kopirovaniSouboruPoBytech(textak, druhy);

    }

    //vrací počet znaků
    public static int spocitejZnaky(String jmeno){
        Path a = Path.of(jmeno);
        try(BufferedReader in = Files.newBufferedReader(a)){
           int pocet = 0;
            int znak;
            //pokud dojde na konec souboru vrátí -1, proto musí být takhe ošetřeno
            while ((znak = in.read()) != -1) {
                pocet++;
            }
           return pocet;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int spocitejRadky(String jmeno){
        Path a = Path.of(jmeno);
        try(BufferedReader in = Files.newBufferedReader(a)){
            int pocetRadku = 0;
            String radek;
            //pokud dojde na konec souboru vrátí null, proto musí být takhe ošetřeno
            while((radek = in.readLine()) != null){
                pocetRadku++;
            }
            return pocetRadku;
        } catch (IOException e) {
            return -1;
        }
    }
    public static void kopirovaniSouboruPoBytech(String zdroj, String cil){
        Path zdrojova = Path.of(zdroj);
        Path cilova = Path.of(cil);
        try(BufferedInputStream b = new BufferedInputStream(Files.newInputStream(zdrojova));
            BufferedOutputStream c = new BufferedOutputStream(Files.newOutputStream(cilova))){

            int znak;
            //pokud dojde na konec souboru vrátí -1, proto musí být takhe ošetřeno
            while ((znak = b.read()) != -1) {
                c.write(znak);
            }

            System.out.println("překopírováno :-)");

        } catch (IOException e) {
            System.out.println("chybička");
        }
    }
}
