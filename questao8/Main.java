package questao8;
import java.util.Arrays;

public class Main {
     public static void main(String[] args) {
        Prato prato = new Prato("Macarrão", 30.0, 20, Arrays.asList("Massa", "Molho", "Queijo"));
        PratoVegano vegano = new PratoVegano("Salada Vegana", 25.0, 10, Arrays.asList("Alface", "Tomate", "Grão-de-bico"), "Selo Vegano");
        PratoGourmet gourmet = new PratoGourmet("Risoto Gourmet", 50.0, 40, Arrays.asList("Arroz", "Cogumelos", "Vinho"), "Chef Ana");

        prato.exibirCardapio();
        System.out.println("Taxa de serviço: " + prato.calcularTaxaServico());
        System.out.println();

        vegano.exibirCardapio();
        System.out.println("Taxa de serviço: " + vegano.calcularTaxaServico());
        System.out.println();

        gourmet.exibirCardapio();
        System.out.println("Taxa de serviço: " + gourmet.calcularTaxaServico());
    }
}
