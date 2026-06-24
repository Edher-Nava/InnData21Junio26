package POO;

public class Raton implements FuncionesBasicas {
    @Override
    public String huir() {
        return "Estoy corriendo";
    }

    @Override
    public String defenderse() {
        return "Estoy roendo";
    }

    @Override
    public String reproducirse() {
        return "Estoy siendo una plaga";
    }
}
