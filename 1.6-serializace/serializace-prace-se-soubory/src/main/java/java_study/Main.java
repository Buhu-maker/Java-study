package java_study;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException{

        String cestaVPromenne = "src/main/java/java_study/soubory/testos2.txt";
        String cestaVPromenneNeexistujici = "src/main/java/java_study/soubory/neexistujici.txt";
        vytvorSoubor(cestaVPromenne, "ahoj světe!");
        System.out.println(existuje(cestaVPromenne) ? "soubor existuje" : "soubor neexistuje");
        System.out.println(existuje(cestaVPromenneNeexistujici) ? "existuje" : "neexistuje");

    }
// metoda na tvorbu souboru ve složce, pokud složka neexistuje tak se take vytvoří
    public static void vytvorSoubor(String jmeno, String obsah) throws IOException {
        Path cesta = Path.of(jmeno);
        //pokud neexistuje složka zápisu tak se vytvoří
        if (cesta.getParent() != null){
            Files.createDirectories(cesta.getParent());
        }
        //vytvoří soubor a zapíše do něj text
        Files.writeString(cesta, obsah);
        //přečte soubor
        System.out.println(Files.readAllLines(cesta));
        //vypíše celou cestu k souboru
        System.out.println(cesta.toAbsolutePath());
    }
//kontorla zda soubor existuje nebo ne
    public static boolean existuje(String jmeno){
        Path cesta = Path.of(jmeno);
        return Files.exists(cesta);

    }


}