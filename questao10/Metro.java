package questao10;

public class Metro extends Transporte {
    boolean eletrico;

    public Metro(int capacidadePassageiros, double velocidadeMaxima, double consumo, double preco, boolean eletrico) {
        super(capacidadePassageiros, velocidadeMaxima, consumo, preco);
        this.eletrico = eletrico;
    }

    @Override
    public double calcularCustoViagem(double distancia) {
        double custo = super.calcularCustoViagem(distancia);
        return custo * 0.7;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("É elétrico: " + (eletrico ? "Sim" : "Não"));
    }
}
