public class TesteContaBancaria {
    public static void main(String[] args) {
        System.out.println("=== Teste de Conta Bancária com Exceções ===\n");

        ContaBancaria conta = new ContaBancaria("João Silva", 1000.00);
        conta.exibirInfo();
        System.out.println();

        System.out.println("--- Teste 1: Depósito ---");
        try {
            conta.depositar(500.00);
            conta.exibirInfo();
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Teste 2: Saque Bem-sucedido ---");
        try {
            conta.sacar(300.00);
            conta.exibirInfo();
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Teste 3: Saque com Saldo Insuficiente ---");
        try {
            conta.sacar(2000.00);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
            System.out.println("Tipo: " + e.getClass().getSimpleName());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Teste 4: Depósito com Valor Negativo ---");
        try {
            conta.depositar(-100.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Teste 5: Saque com Valor Negativo ---");
        try {
            conta.sacar(-50.00);
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Estado Final da Conta ---");
        conta.exibirInfo();
        System.out.println("\nTeste concluído!");
    }
}
