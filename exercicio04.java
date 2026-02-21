public class SomaImparesArray {
    public static void main(String[] args) {
        // Declara e inicializa um array de inteiros com números pré-definidos
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        // Variável para armazenar a soma dos números ímpares
        int somaImpares = 0;

        System.out.println("Array de números: ");
        // Exibe os números do array
        for (int numero : numeros) {
            System.out.print(numero + " ");
        }
        System.out.println("\n");

        // Utiliza um laço for-each para percorrer o array
        for (int numero : numeros) {
            // Verifica se o número é ímpar (o resto da divisão por 2 é diferente de 0)
            if (numero % 2 != 0) {
                somaImpares += numero; // Adiciona o número ímpar à soma
            }
        }

        // Exibe o resultado final da soma dos números ímpares
        System.out.println("A soma dos números ímpares no array é: " + somaImpares);
    }
}
