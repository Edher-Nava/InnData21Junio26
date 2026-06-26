package clasesCompuestas;

public class Motor {
    // Atributos
    private Integer cilindros;
    private Integer tamanio;
    private String potencia;

    // Constructores
    public Motor() {
    }

    public Motor(Integer cilindros, Integer tamanio, String potencia) {
        this.cilindros = cilindros;
        this.tamanio = tamanio;
        this.potencia = potencia;
    }

    // Getters y Setters
    public Integer getCilindros() {
        return cilindros;
    }

    public void setCilindros(Integer cilindros) {
        this.cilindros = cilindros;
    }

    public Integer getTamaño() {
        return tamanio;
    }

    public void setTamaño(Integer tamaño) {
        this.tamanio = tamaño;
    }

    public String getPotencia() {
        return potencia;
    }

    public void setPotencia(String potencia) {
        this.potencia = potencia;
    }
}
