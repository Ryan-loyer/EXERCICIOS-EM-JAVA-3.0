package questao4;

public class Main {
     public static void main(String[] args) {
        Imovel imovel = new Imovel("Rua A, 123", 80.0, 3, 300000.0);
        Apartamento apto = new Apartamento("Av. B, 456", 60.0, 2, 250000.0, 5, 400.0);
        Casa casa = new Casa("Rua C, 789", 120.0, 4, 500000.0, 50.0, true);

        imovel.exibirCaracteristicas();
        System.out.println("Taxa de administração: " + imovel.calcularTaxaAdministracao());
        System.out.println();

        apto.exibirCaracteristicas();
        System.out.println("Taxa de administração: " + apto.calcularTaxaAdministracao());
        System.out.println();

        casa.exibirCaracteristicas();
        System.out.println("Taxa de administração: " + casa.calcularTaxaAdministracao());
    }
}
