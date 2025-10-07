package questao7;

public class Main {
    public static void main(String[] args) {
        Esporte esporte = new Esporte("Vôlei", 6, 60, 8);
        Futebol futebol = new Futebol("Futebol", 11, 90, 10, 105.0);
        Basquete basquete = new Basquete("Basquete", 5, 48, 9, 3.05);

        esporte.exibirRegras();
        System.out.println("Custo do equipamento: R$ " + esporte.calcularCustoEquipamento());
        System.out.println();

        futebol.exibirRegras();
        System.out.println("Custo do equipamento: R$ " + futebol.calcularCustoEquipamento());
        System.out.println();

        basquete.exibirRegras();
        System.out.println("Custo do equipamento: R$ " + basquete.calcularCustoEquipamento());
    }
}
