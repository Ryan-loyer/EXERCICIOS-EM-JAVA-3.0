package questao3;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso("Java Básico", 40, 500.0, "Básico");
        CursoPresencial presencial = new CursoPresencial("Java Intermediário", 60, 800.0, "Intermediário", "Sala 101");
        CursoOnline online = new CursoOnline("Java Avançado", 80, 1000.0, "Avançado", "Udemy");

        curso.exibirInformacoes();
        System.out.println("Desconto: " + curso.calcularDesconto());
        System.out.println();

        presencial.exibirInformacoes();
        System.out.println("Desconto: " + presencial.calcularDesconto());
        System.out.println();

        online.exibirInformacoes();
        System.out.println("Desconto: " + online.calcularDesconto());
    }
}
