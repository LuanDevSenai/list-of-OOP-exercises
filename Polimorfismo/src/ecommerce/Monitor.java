package ecommerce;

public class Monitor extends Eletronico {
    private double tamanhoTela;
    private String resolucao;
    private int taxaAtualizacao;

    public Monitor(String nomeLoja, double preco, String marca, int consumoEnergia,
                   String voltagem, String garantia, String conectividade,
                   double tamanhoTela, String resolucao, int taxaAtualizacao) {
        super(nomeLoja, preco, marca, consumoEnergia, voltagem, garantia, conectividade);
        this.tamanhoTela = tamanhoTela;
        this.resolucao = resolucao;
        this.taxaAtualizacao = taxaAtualizacao;
    }

    @Override
    public String getDescricao() {
        return "[Monitor] " + super.getDescricao()
                + " | Tela: " + tamanhoTela + "\""
                + " | Resolução: " + resolucao
                + " | Taxa: " + taxaAtualizacao + "Hz"
                + " | Preço: R$ " + String.format("%.2f", preco);
    }
}
