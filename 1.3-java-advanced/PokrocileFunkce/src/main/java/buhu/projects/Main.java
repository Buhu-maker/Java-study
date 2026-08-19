package buhu.projects;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {



        //stream api testing
        List<Integer> cisla = List.of(12,22,36,5,9,12,58,100,46,18,88,3,19);

        cisla.stream()
                .filter(k -> k > 5)
                .filter(k -> k % 2 == 0)
                .sorted()
                .map(k -> k * 10)
                .forEach(k-> System.out.print(k + " "));

        System.out.println();

        List<String> jmena = List.of("Petr", "Anna", "Kubo", "Zuzana", "Jan");

        jmena.stream()
                .filter(j -> j.length() > 3)
                .map(String::toUpperCase)
                .forEach(System.out::println);



    }
}