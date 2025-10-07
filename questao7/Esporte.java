package questao7;

public class Esporte {
    String nome;
    int numeroJogadores;
    int duracaoPartida; 
    int popularidade;

    public Esporte(String nome, int numeroJogadores, int duracaoPartida, int popularidade) {
        this.nome = nome;
        this.numeroJogadores = numeroJogadores;
        this.duracaoPartida = duracaoPartida;
        this.popularidade = popularidade;
    }

    public double calcularCustoEquipamento() {
        return 500.0;
    }

    public void exibirRegras() {
        System.out.println("Nome: " + nome);
        System.out.println("Número de jogadores: " + numeroJogadores);
        System.out.println("Duração da partida: " + duracaoPartida + " minutos");
        System.out.println("Popularidade: " + popularidade);
    }
}
