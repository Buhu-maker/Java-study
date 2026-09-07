package buhu.projects;
import com.sun.source.tree.IfTree;

import java.util.HashMap;
import java.util.*;
import java.util.Map;
public class Main {
    public static void main(String[] args) {


        //list + změna listu na set
       /* List<String> jmena = List.of("Petr", "Jana", "Karel", "Petr", "Eva");
        System.out.println(jmena);
        System.out.println(jmena.size());
        System.out.println(jmena.contains("Karel"));

        Set<String> setJmen = new HashSet<>(jmena);
        System.out.println(setJmen);
        System.out.println(setJmen.size());
*/



        //zadani: Pomocí Map<String, Integer> spočítej, kolikrát se každé slovo v listu vyskytuje (klasicky cyklem, bez streamů — ty budou až na řadě později). Výsledek vypiš.

        List<String> slova = List.of("java", "kotlin", "java", "python", "java", "kotlin");

        Map<String, Integer> mapa = new HashMap<>();
        for (String slovo : slova){
            if (!mapa.containsKey(slovo)){
                mapa.put(slovo, 1);

            } else {
                int aktualni = mapa.get(slovo);
                mapa.put(slovo, aktualni + 1);
            }

        }
        System.out.println(mapa);



    }
}