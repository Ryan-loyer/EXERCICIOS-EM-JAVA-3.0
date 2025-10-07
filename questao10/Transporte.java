package questao10;

public class Transporte {
    int capacidadePassageiros;
    double velocidadeMaxima;
    double consumo; 
    double preco;

    public Transporte(int capacidadePassageiros, double velocidadeMaxima, double consumo, double preco) {
        this.capacidadePassageiros = capacidadePassageiros;
        this.velocidadeMaxima = velocidadeMaxima;
        this.consumo = consumo;
        this.preco = preco;
    }

    public double calcularCustoViagem(double distancia) {
        return (distancia / consumo) * 5.50;
    }

    public void exibirDados() {
        System.out.println("Capacidade: " + capacidadePassageiros);
        System.out.println("Velocidade máxima: " + velocidadeMaxima + " km/h");
        System.out.println("Consumo: " + consumo);
        System.out.println("Preço: " + preco);
    }
}
