package finance_projekt;

public class KonfiguraceException extends RuntimeException {


    public KonfiguraceException(String zprava) {
        super(zprava);
    }
    public KonfiguraceException(String zprava, Throwable cause){
        super(zprava, cause);
    }



}
