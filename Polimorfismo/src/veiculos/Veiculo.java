package veiculos;

public class Veiculo {
    protected String placa;
    protected String marca;
    protected String modelo;
    protected int ano;

    public Veiculo(String placa, String marca, String modelo, int ano) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String tipoDeVeiculo() {
        return "Veículo";
    }

    public void exibirDados() {
        System.out.println("Placa: " + placa);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }
}
