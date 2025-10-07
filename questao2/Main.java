package questao2;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaSimples = new ContaBancaria(123, "João", 500.0);
        contaSimples.depositar(200.0);
        contaSimples.sacar(100.0);
        contaSimples.consultarSaldo();
        System.out.println();

        ContaCorrente contaCorrente = new ContaCorrente(456, "Maria", 300.0, 200.0);
        contaCorrente.depositar(100.0);
        contaCorrente.sacar(550.0); 
        contaCorrente.consultarSaldo();
        System.out.println();

        ContaPoupanca contaPoupanca = new ContaPoupanca(789, "Carlos", 1000.0, 0.05);
        contaPoupanca.depositar(500.0);
        contaPoupanca.aplicarRendimento();
        contaPoupanca.consultarSaldo();
    }
}
