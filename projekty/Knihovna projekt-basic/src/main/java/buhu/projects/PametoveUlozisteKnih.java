package buhu.projects;
import buhu.projects.knihaAPotomci.Kniha;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PametoveUlozisteKnih implements UlozisteKnih {
    protected List<Kniha> knihy = new ArrayList<>();

    @Override
    public void pridat(Kniha[] knizky){
        knihy.addAll(Arrays.asList(knizky));
    }

    @Override
    public List<Kniha> vsechnyKnihy(){
        return List.copyOf(knihy);
    }

    @Override
    public void odebratPodleIsbn(String isbn) {
        knihy.removeIf(kniha -> kniha.getIsbn().equals(isbn));
    }
}
