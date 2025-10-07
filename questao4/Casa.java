package questao4;

public class Casa extends Imovel {
    double areaQuintal;
    boolean temPiscina;

    public Casa(String endereco, double area, int numeroQuartos, double preco, double areaQuintal, boolean temPiscina) {
        super(endereco, area, numeroQuartos, preco);
        this.areaQuintal = areaQuintal;
        this.temPiscina = temPiscina;
    }

    @Override
    public double calcularTaxaAdministracao() {
        return preco * 0.10; // 10% do preço
    }

    @Override
    public void exibirCaracteristicas() {
        super.exibirCaracteristicas();
        System.out.println("Área do Quintal: " + areaQuintal);
        System.out.println("Tem piscina: " + (temPiscina ? "Sim" : "Não"));
    }
}
