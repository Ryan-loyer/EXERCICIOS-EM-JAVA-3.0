package questao4;

public class Imovel {
    String endereco;
    double area;
    int numeroQuartos;
    double preco;

    public Imovel(String endereco, double area, int numeroQuartos, double preco) {
        this.endereco = endereco;
        this.area = area;
        this.numeroQuartos = numeroQuartos;
        this.preco = preco;
    }

    public double calcularTaxaAdministracao() {
        return preco * 0.08;
    }

    public void exibirCaracteristicas() {
        System.out.println("Endereço: " + endereco);
        System.out.println("Área: " + area);
        System.out.println("Número de Quartos: " + numeroQuartos);
        System.out.println("Preço: " + preco);
    }
}
