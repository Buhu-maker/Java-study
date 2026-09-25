package finance_projekt;

import java.util.Map;

public class metody {


    public metody() {
    }

    public static int nactiCislo(Map<String, String> config, String klic) {
        String hodnota = config.get(klic);
        if (hodnota == null) {
            throw new KonfiguraceException("Chybí povinný klíč: " + klic);
        }
        try {
            return Integer.parseInt(hodnota);
        } catch (NumberFormatException e){
            throw new KonfiguraceException("neplatný klíč ", e);
        }
    }
}

