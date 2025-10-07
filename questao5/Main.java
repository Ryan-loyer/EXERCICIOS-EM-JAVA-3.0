package questao5;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico produto = new ProdutoEletronico("Samsung", "TV 4K", 3000.0, "110V");
        Smartphone celular = new Smartphone("Apple", "iPhone 14", 7000.0, "Bivolt", 6.1, 3200);
        Notebook notebook = new Notebook("Dell", "Inspiron", 5000.0, "220V", "Intel i7", 16);

        produto.exibirEspecificacoes();
        System.out.println("Garantia Estendida: " + produto.calcularGarantiaEstendida());
        System.out.println();

        celular.exibirEspecificacoes();
        System.out.println("Garantia Estendida: " + celular.calcularGarantiaEstendida());
        System.out.println();

        notebook.exibirEspecificacoes();
        System.out.println("Garantia Estendida: " + notebook.calcularGarantiaEstendida());
    }
}
