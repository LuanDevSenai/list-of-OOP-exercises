package funcionarios;

public class Desenvolvedor extends Funcionario {
    private int horasExtras;
    private double valorHoraExtra;

    public Desenvolvedor(String nome, String cpf, double salarioBase, int horasExtras, double valorHoraExtra) {
        super(nome, cpf, salarioBase);
        this.horasExtras = horasExtras;
        this.valorHoraExtra = valorHoraExtra;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasExtras * valorHoraExtra);
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Desenvolvedor ---");
        super.exibirDados();
        System.out.println("Horas extras: " + horasExtras);
    }
}
