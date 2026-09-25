package finance_projekt;

import java.util.Map;

public class Main {
    public static void main(String[] args) {


        Map<String, String> config = Map.of(
                "port", "8080",
                "timeout", "abc",
                "host", "localhost"
        );

        try {
            int timeout = metody.nactiCislo(config, "port");
            System.out.println(timeout);
        } catch (KonfiguraceException e){
            System.out.println(e.getMessage());
            System.out.println(e.getCause());
        }
    }
}