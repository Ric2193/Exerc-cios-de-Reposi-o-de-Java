public class Circulo {
    private double raio;
    private static final double PI = Math.PI;

    public Circulo(double raio) {
        setRaio(raio);
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        if (raio <= 0) {
            throw new IllegalArgumentException("O raio deve ser um valor positivo e maior que zero!");
        }
        this.raio = raio;
    }

    public double calcularArea() {
        return PI * raio * raio;
    }

    public double calcularPerimetro() {
        return 2 * PI * raio;
    }

    public static void main(String[] args) {
        try {
            Circulo circulo1 = new Circulo(5.0);
            System.out.println("Círculo 1:");
            System.out.println("Raio: " + circulo1.getRaio());
            System.out.println("Área: " + String.format("%.2f", circulo1.calcularArea()));
            System.out.println("Perímetro: " + String.format("%.2f", circulo1.calcularPerimetro()));

            System.out.println("\nTentando criar um círculo com raio negativo...");
            Circulo circulo2 = new Circulo(-3.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            Circulo circulo3 = new Circulo(4.0);
            System.out.println("\nAlterando o raio para um valor inválido...");
            circulo3.setRaio(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
