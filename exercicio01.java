import java.util.Scanner;

/**
 * A classe CalculadoraMedia calcula a média aritmética de três notas
 * e informa a situação do aluno (Aprovado, Recuperação ou Reprovado).
 */
public class CalculadoraMedia {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        System.out.println("Calculadora de Média");
        // Solicita e lê a primeira nota
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        // Solicita e lê a segunda nota
        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        // Solicita e lê a terceira nota
        System.out.print("Digite a terceira nota: ");
        double nota3 = scanner.nextDouble();

        // Calcula a média aritmética das notas
        double media = (nota1 + nota2 + nota3) / 3;

        // Exibe a média formatada com duas casas decimais
        System.out.printf("\nMédia: %.2f\n", media);

        // Utiliza uma estrutura if-else para determinar a situação do aluno
        if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else if (media >= 5 && media < 7) {
            System.out.println("Situação: Recuperação");
        } else {
            System.out.println("Situação: Reprovado");
        }

        // Fecha o objeto Scanner para liberar recursos
        scanner.close();
    }
}
