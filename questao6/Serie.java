package questao6;

public class Serie extends Midia {
    int numeroTemporadas;
    int episodiosPorTemporada;

    public Serie(String titulo, int anoLancamento, int duracao, double preco, int numeroTemporadas, int episodiosPorTemporada) {
        super(titulo, anoLancamento, duracao, preco);
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    @Override
    public double calcularPrecoAluguel() {
        return preco * 0.12;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Número de temporadas: " + numeroTemporadas);
        System.out.println("Episódios por temporada: " + episodiosPorTemporada);
    }
}