package POO;

public class Loro extends Animal {
    private String color;

    public Loro(String nombre, Integer edad, String color) {
        super(nombre, edad);
        this.color = color;
    }

    @Override
    public void correr() {
        System.out.println("Estoy tratando de volar!!!");
    }

    @Override
    public void emitirSonido() {
        System.out.println("Estoy cantando");
    }

    @Override
    public void comer() {
        System.out.println("Estoy comiendo semillas");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
