package questao9;

public class Livro {
    String titulo;
    String autor;
    int anoPublicacao;
    double preco;

    public Livro(String titulo, String autor, int anoPublicacao, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
    }

    public double calcularMultaAtraso(int diasAtraso) {
        return diasAtraso * 2.0;
    }

    public void exibirFichaCatalografica() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de publicação: " + anoPublicacao);
        System.out.println("Preço: " + preco);
    }
}
