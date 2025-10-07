package questao2;

public class ContaPoupanca extends ContaBancaria {
    double taxaRendimento;

    public ContaPoupanca(int numeroConta, String titular, double saldo, double taxaRendimento) {
        super(numeroConta, titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimento() {
        saldo += saldo * taxaRendimento;
        System.out.println("Rendimento aplicado. Novo saldo: " + saldo);
    }
}