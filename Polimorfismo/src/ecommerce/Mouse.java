package ecommerce;

public class Mouse extends Acessorio {
    private String tipoSensor;
    private boolean semFio;

    public Mouse(String nomeLoja, double preco, String marca, String material,
                 String compatibilidade, double peso, String portabilidade,
                 String tipoSensor, boolean semFio) {
        super(nomeLoja, preco, marca, material, compatibilidade, peso, portabilidade);
        this.tipoSensor = tipoSensor;
        this.semFio = semFio;
    }

    @Override
    public String getDescricao() {
        return "[Mouse] " + super.getDescricao()
                + " | Sensor: " + tipoSensor
                + " | Sem fio: " + (semFio ? "Sim" : "Não")
                + " | Preço: R$ " + String.format("%.2f", preco);
    }
}
