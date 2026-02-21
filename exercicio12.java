public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) throws IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do depósito deve ser positivo!");
        }
        saldo += valor;
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
    }

    public void sacar(double valor) throws SaldoInsuficienteException, IllegalArgumentException {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser positivo!");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente! Saldo atual: R$ " + String.format("%.2f", saldo) +
                " | Valor solicitado: R$ " + String.format("%.2f", valor)
            );
        }
        saldo -= valor;
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
    }

    public void exibirInfo() {
        System.out.println("=== Informações da Conta ===");
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("============================");
    }

    @Override
    public String toString() {
        return "ContaBancaria{" +
                "titular='" + titular + '\'' +
                ", saldo=" + String.format("%.2f", saldo) +
                '}';
    }
}
