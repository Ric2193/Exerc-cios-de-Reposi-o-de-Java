public class TesteHeranca {
    public static void main(String[] args) {
        System.out.println("=== Teste de Herança ===\n");

        CarroHeranca carro = new CarroHeranca("Honda", "Civic", 4);
        System.out.println("Carro criado:");
        System.out.println(carro.toString());
        System.out.println();

        Moto moto = new Moto("Yamaha", "YZF-R1", 998);
        System.out.println("Moto criada:");
        System.out.println(moto.toString());
        System.out.println();

        System.out.println("=== Polimorfismo ===");
        Veiculo veiculo1 = carro;
        Veiculo veiculo2 = moto;

        System.out.println("Veículo 1: " + veiculo1.toString());
        System.out.println("Veículo 2: " + veiculo2.toString());
        System.out.println();

        System.out.println("=== Informações Específicas ===");
        System.out.println("Número de portas do carro: " + carro.getNumeroDePortas());
        System.out.println("Cilindradas da moto: " + moto.getCilindradas());
    }
}
