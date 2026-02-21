import java.util.Scanner;

/**
 * A classe TabuadaFor solicita um número inteiro ao usuário
 * e exibe a tabuada de multiplicação desse número de 1 a 10
 * utilizando um laço for tradicional.
 */
public class TabuadaFor {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita e lê o número inteiro para a tabuada
        System.out.print("Digite um número inteiro para a tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("\nTabuada de " + numero + ":");
        // Loop for para calcular e exibir a tabuada de 1 a 10
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        // Fecha o objeto Scanner para liberar recursos
        scanner.close();
    }
}
