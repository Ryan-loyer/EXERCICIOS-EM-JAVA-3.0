package questao3;

public class Curso {
    String nome;
    int cargaHoraria;
    double preco;
    String nivel; 
    
    public Curso(String nome, int cargaHoraria, double preco, String nivel) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.preco = preco;
        this.nivel = nivel;
    }

    public double calcularDesconto() {
        return preco * 0.10; 
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Carga Horária: " + cargaHoraria);
        System.out.println("Preço: " + preco);
        System.out.println("Nível: " + nivel);
    }
}
