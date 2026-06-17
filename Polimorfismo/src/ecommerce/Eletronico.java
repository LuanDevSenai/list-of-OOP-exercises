package ecommerce;

public class Eletronico extends Produto {
    protected int consumoEnergia;
    protected String voltagem;
    protected String garantia;
    protected String conectividade;

    public Eletronico(String nomeLoja, double preco, String marca, int consumoEnergia,
                      String voltagem, String garantia, String conectividade) {
        super(nomeLoja, preco, marca);
        this.consumoEnergia = consumoEnergia;
        this.voltagem = voltagem;
        this.garantia = garantia;
        this.conectividade = conectividade;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao()
                + " | Consumo: " + consumoEnergia + "W"
                + " | Voltagem: " + voltagem
                + " | Garantia: " + garantia
                + " | Conectividade: " + conectividade;
    }
}
