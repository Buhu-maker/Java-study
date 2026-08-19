package buhu.projects;

import java.util.Arrays;

public class Pole {
    public static void main(String[] args) {

/*        /////////////// ZADÁNÍ \\\\\\\\\\\\\\\\\\
        Cvičení: Zpracování známek

        Máš pole známek studenta. Napiš program, který:

        Vytvoří pole int[] znamky = {1, 2, 3, 1, 5, 2, 4}
        Vypíše všechny známky pomocí for-each
        Spočítá průměr známek
        Vytvoří kopii pole a v kopii nahradí všechny pětky za čtyřky (originál zůstane nedotčený)
        Pomocí Arrays.toString() vypíše originál i upravenou kopii vedle sebe pro porovnání
*/
        // pole se známkami
        int[] znamky = {1, 2, 3, 1, 5, 2, 4};
        System.out.println("Výpis známek: ");
        //cyklus pro průchod polem a výpis známek
        for(int vypisVsech : znamky){
            System.out.println(vypisVsech);
        }
        //průměr
        double soucet = 0;
        for(int znamka : znamky){
            soucet += znamka;
        }
        double prumer = soucet / znamky.length;
        System.out.printf("Průměr: %.1f%n", prumer);

        //kopírované pole, kde se nahrazuje 4 za 5 --> pro přístup k indexům použiju klasický for
        //v podmínce nepoužívám pole ale jen "i" a i poté použíju v cyklu jako index pole
        int[] kopie = Arrays.copyOf(znamky, znamky.length);
        for(int i = 0; i < kopie.length; i++) {
            if (kopie[i] == 5) {
                kopie[i] = 4;
            }
        }
        System.out.println("Kopírované a upravené známky: " + Arrays.toString(kopie));
        System.out.println("Původní známky: " + Arrays.toString(znamky));

        //porovnávání polí, průchod pomocí for loopu stejně jako dříve --> for-each nefungoval a vypisoval vždy ke každé hodnote původního pole všechny hodnoty kopírovaného pole
        System.out.println("porovnání vedle sebe: ");
        for (int i = 0; i < znamky.length; i++){
            System.out.println(znamky[i] + ", " + kopie[i]);
        }

            }
        }







