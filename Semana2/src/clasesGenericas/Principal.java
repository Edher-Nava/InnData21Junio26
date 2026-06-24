package clasesGenericas;

public class Principal {
    public static void main(String[] args) {
        Bolsa<Paleta> bolsaDePaletas = new Bolsa<>();
        bolsaDePaletas.add(new Paleta("Tuptsi", 15.0, "Fresa"));
        bolsaDePaletas.add(new Paleta("Vero", 20.0, "Sandia"));

        Bolsa<Soda> bolsaDeSodas = new Bolsa<>();
        bolsaDeSodas.add(new Soda("Coca-Cola", "Cola"));
        bolsaDeSodas.add(new Soda("Jarrito", "Piña"));

        System.out.println(bolsaDePaletas.geLista().stream().toList());
    }
}
