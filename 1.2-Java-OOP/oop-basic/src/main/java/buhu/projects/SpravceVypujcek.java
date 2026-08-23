package buhu.projects;

import buhu.projects.knihaAPotomci.Kniha;
import buhu.projects.Vypujcka;
import java.util.ArrayList;
import java.util.List;

public class SpravceVypujcek {

    private List<Vypujcka> vypujcky = new ArrayList<>();


    public void pridatKnihu(Vypujcka vypujcka){
        vypujcky.add(vypujcka);
        }

        public void pujcitKnihu(Vypujcka vypujcka){
        vypujcka.pujcit();
        vypujcky.add(vypujcka);
    }
        public void vratitKnihu(Vypujcka vypujcka){ vypujcka.vratit();}

        public List<Vypujcka> vsechnyVypujcky(){return List.copyOf(vypujcky);}



}


