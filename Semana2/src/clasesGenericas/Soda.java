package clasesGenericas;

public class Soda {
    // Atributos
    private String marca;
    private String sabor;

    // Constructor
    public Soda(String marca, String sabor) {
        this.marca = marca;
        this.sabor = sabor;
    }

    // Getters & Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }
}
