package questao8;
import java.util.List;

public class Prato {
    String nome;
    double preco;
    int tempoPreparo;
    List<String> ingredientes;

    public Prato(String nome, double preco, int tempoPreparo, List<String> ingredientes) {
        this.nome = nome;
        this.preco = preco;
        this.tempoPreparo = tempoPreparo;
        this.ingredientes = ingredientes;
    }

    public double calcularTaxaServico() {
        return preco * 0.10;
    }

    public void exibirCardapio() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Tempo de preparo: " + tempoPreparo + " min");
        System.out.println("Ingredientes: " + ingredientes);
    }
}
