package questao9;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899, 40.0);
        LivroDidatico didatico = new LivroDidatico("Matemática Básica", "Paulo Silva", 2020, 60.0, "Matemática");
        LivroRaro raro = new LivroRaro("Primeira Edição", "Autor Famoso", 1920, 500.0, true);

        livro.exibirFichaCatalografica();
        System.out.println("Multa por 3 dias de atraso: R$ " + livro.calcularMultaAtraso(3));
        System.out.println();

        didatico.exibirFichaCatalografica();
        System.out.println("Multa por 3 dias de atraso: R$ " + didatico.calcularMultaAtraso(3));
        System.out.println();

        raro.exibirFichaCatalografica();
        System.out.println("Multa por 3 dias de atraso: R$ " + raro.calcularMultaAtraso(3));
    }
}
