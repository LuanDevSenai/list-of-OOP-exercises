package veiculos;

public class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String placa, String marca, String modelo, int ano, double capacidadeCarga) {
        super(placa, marca, modelo, ano);
        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public String tipoDeVeiculo() {
        return "Caminhão de carga";
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Capacidade de carga: " + capacidadeCarga + " ton");
    }
}
