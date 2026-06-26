package ejercicioBodega;

import java.util.ArrayList;
import java.util.List;

public class Bodega <T>{
    List<T> articulos = new ArrayList<>();

    public void add(T articulo) {
        articulos.add(articulo);
    }

    public List<T> getArticulos() {
        return articulos;
    }
}
