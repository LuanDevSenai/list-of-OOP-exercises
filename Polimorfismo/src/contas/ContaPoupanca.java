package contas;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String numero, String titular, double saldo, double taxaRendimento) {
        super(numero, titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public String tipoDeConta() {
        return "Conta Poupança";
    }

    public void aplicarRendimento() {
        double rendimento = saldo * taxaRendimento;
        saldo += rendimento;
        System.out.println("Rendimento aplicado: R$ " + String.format("%.2f", rendimento));
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Conta Poupança ---");
        super.exibirDados();
    }
}
