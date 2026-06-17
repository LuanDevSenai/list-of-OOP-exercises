package funcionarios;

public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, String cpf, double salarioBase, double bonus) {
        super(nome, cpf, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonus;
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Gerente ---");
        super.exibirDados();
        System.out.println("Bônus: R$ " + String.format("%.2f", bonus));
    }
}
