package questao6;

public class Main {
    public static void main(String[] args) {
        Midia midia = new Midia("Documentário", 2020, 90, 30.0);
        Filme filme = new Filme("O Grande Diretor", 2022, 120, 40.0, "Ana Souza", "Drama");
        Serie serie = new Serie("Aventuras", 2021, 600, 50.0, 3, 10);

        midia.exibirInfo();
        System.out.println("Preço do aluguel: " + midia.calcularPrecoAluguel());
        System.out.println();

        filme.exibirInfo();
        System.out.println("Preço do aluguel: " + filme.calcularPrecoAluguel());
        System.out.println();

        serie.exibirInfo();
        System.out.println("Preço do aluguel: " + serie.calcularPrecoAluguel());
    }
}
