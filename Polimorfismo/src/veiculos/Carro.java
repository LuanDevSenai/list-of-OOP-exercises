package veiculos;

public class Carro extends Veiculo {
    private int numPortas;

    public Carro(String placa, String marca, String modelo, int ano, int numPortas) {
        super(placa, marca, modelo, ano);
        this.numPortas = numPortas;
    }

    @Override
    public String tipoDeVeiculo() {
        return "Carro de passeio";
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Portas: " + numPortas);
    }
}
