package POO;

public class Delfin implements FuncionesBasicas{
    @Override
    public String huir() {
        return "Estoy nadando";
    }

    @Override
    public String defenderse() {
        return "Estoy atacando";
    }

    @Override
    public String reproducirse() {
        return "isPregnant";
    }
}
