public class Circulo implements Figura {
    int x, y;
    double radio;

    public Circulo () {
        this.x = 0;
        this.y = 0;
        this.radio = radio;
    }

    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }

    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}
