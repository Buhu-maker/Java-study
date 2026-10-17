package main;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //příklad na vyhození výjímky když uživatel nezadá číslo
     /*   System.out.println(parseNeboVychozi("42", 0));
        System.out.println(parseNeboVychozi("abc", 0));
        System.out.println(parseNeboVychozi(null, -1));
        System.out.println(parseNeboVychozi("  7  ", 0));


    }


        public static int parseNeboVychozi(String vstup, int vychozi) {

            if (vstup == null) {
                return vychozi;
            }
                try {
                    return Integer.parseInt(vstup);
                } catch (NumberFormatException n) {
                    return vychozi;
                }

        }
    }*/


    Ucet ucet1 = new Ucet(500);
    ucet1.vyber(2000);
    ucet1.vyber(-1);

    }
}