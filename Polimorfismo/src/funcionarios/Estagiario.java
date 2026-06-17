package funcionarios;

public class Estagiario extends Funcionario {
    private double bolsa;

    public Estagiario(String nome, String cpf, double bolsa) {
        super(nome, cpf, 0);
        this.bolsa = bolsa;
    }

    @Override
    public double calcularSalario() {
        return bolsa;
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Estagiário ---");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Bolsa: R$ " + String.format("%.2f", calcularSalario()));
    }
}
