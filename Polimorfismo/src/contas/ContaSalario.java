package contas;

public class ContaSalario extends ContaBancaria {
    private String empresa;

    public ContaSalario(String numero, String titular, double saldo, String empresa) {
        super(numero, titular, saldo);
        this.empresa = empresa;
    }

    @Override
    public String tipoDeConta() {
        return "Conta Salário";
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Conta Salário ---");
        super.exibirDados();
        System.out.println("Empresa: " + empresa);
    }
}
