package contas;

public class ContaCorrente extends ContaBancaria {
    private double taxaManutencao;

    public ContaCorrente(String numero, String titular, double saldo, double taxaManutencao) {
        super(numero, titular, saldo);
        this.taxaManutencao = taxaManutencao;
    }

    @Override
    public String tipoDeConta() {
        return "Conta Corrente";
    }

    public void descontarTaxa() {
        saldo -= taxaManutencao;
        System.out.println("Taxa de manutenção descontada: R$ " + String.format("%.2f", taxaManutencao));
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Conta Corrente ---");
        super.exibirDados();
    }
}
