package clasesGenericas;

import java.util.ArrayList;
import java.util.List;

public class Bolsa <T>{
    List<T> bolsa = new ArrayList<>();

    // Métodos que ya existen en ArrayList
    public void add(T objecto) {
        bolsa.add(objecto);
    }

    public List<T> geLista() {
        return bolsa;
    }
}
