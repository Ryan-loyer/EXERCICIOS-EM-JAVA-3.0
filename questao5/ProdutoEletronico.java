package questao5;

public class ProdutoEletronico {
    String marca;
    String modelo;
    double preco;
    String voltagem;

    public ProdutoEletronico(String marca, String modelo, double preco, String voltagem) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.voltagem = voltagem;
    }

    public double calcularGarantiaEstendida() {
        return preco * 0.15; 
    }

    public void exibirEspecificacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Preço: " + preco);
        System.out.println("Voltagem: " + voltagem);
    }
}
