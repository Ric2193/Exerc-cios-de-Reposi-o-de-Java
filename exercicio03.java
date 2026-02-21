import java.util.Random;
import java.util.Scanner;

/**
 * A classe AdivinheONumero implementa um jogo onde o usuário tenta adivinhar
 * um número aleatório gerado entre 1 e 100. O programa fornece dicas
 * (muito alto/muito baixo) e informa o número de tentativas no final.
 */
public class AdivinheONumero {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        // Cria um objeto Random para gerar números aleatórios
        Random random = new Random();
        // Gera um número aleatório entre 1 e 100 (inclusive)
        int numeroAleatorio = random.nextInt(100) + 1;
        // Inicializa o contador de tentativas
        int tentativas = 0;
        // Variável para armazenar o palpite do usuário
        int palpite;

        System.out.println("Bem-vindo ao jogo Adivinhe o Número!");
        System.out.println("Tente adivinhar um número entre 1 e 100.");

        // Loop while que continua até o usuário acertar o número
        while (true) {
            System.out.print("Digite seu palpite: ");
            palpite = scanner.nextInt();
            tentativas++;

            // Verifica se o palpite está correto
            if (palpite == numeroAleatorio) {
                System.out.println("Parabéns! Você acertou o número " + numeroAleatorio + " em " + tentativas + " tentativas.");
                break; // Sai do loop se o palpite estiver correto
            } else if (palpite < numeroAleatorio) {
                System.out.println("Muito baixo! Tente novamente.");
            } else {
                System.out.println("Muito alto! Tente novamente.");
            }
        }

        // Fecha o objeto Scanner para liberar recursos
        scanner.close();
    }
}
