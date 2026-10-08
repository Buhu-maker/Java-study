package java_study;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {



//třída mimo main jen na zkoušku opravy AtomicInteger






    private final AtomicInteger nextId = new AtomicInteger(0);

    public  int generateId() {
        return nextId.incrementAndGet();

    }

}
