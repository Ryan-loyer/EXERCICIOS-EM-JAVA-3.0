package questao1;

public class Main {
    public static void main(String[] args) {
        Veiculo carro = new Veiculo("Toyota", "Corolla", 2023, 120000);
        Moto moto = new Moto("Honda", "BROS 160", 2025, 27000, 160);
        Caminhao caminhao = new Caminhao("Mercedes", "710", 2008, 800000, 12);

        carro.exibirDetalhes();
        System.out.println("IPVA: " + carro.calcularIpva());
        System.out.println();

        moto.exibirDetalhes();
        System.out.println("IPVA: " + moto.calcularIpva());
        System.out.println();

        caminhao.exibirDetalhes();
        System.out.println("IPVA: " + caminhao.calcularIpva());
    }
}
