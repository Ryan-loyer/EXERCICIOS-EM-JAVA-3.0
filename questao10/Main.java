package questao10;

public class Main {
    public static void main(String[] args) {
        Transporte comum = new Transporte(40, 120, 5.0, 200000.0);
        Onibus onibus = new Onibus(50, 100, 3.5, 350000.0, 3);
        Metro metro = new Metro(200, 90, 20.0, 1000000.0, true);

        comum.exibirDados();
        System.out.println("Custo viagem (100km): R$ " + comum.calcularCustoViagem(100));
        System.out.println();

        onibus.exibirDados();
        System.out.println("Custo viagem (100km): R$ " + onibus.calcularCustoViagem(100));
        System.out.println();

        metro.exibirDados();
        System.out.println("Custo viagem (100km): R$ " + metro.calcularCustoViagem(100));
    }
}
