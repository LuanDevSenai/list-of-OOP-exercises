package exercicio3;

public class Produto {
    private String nome;
    private int estoque;

    public Produto(String nome, int estoque) {
        this.nome = nome;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }

    public void retirar(int quantidade) {
        if (quantidade > estoque) {
            throw new OutOfStockException(nome, estoque, quantidade);
        }
        estoque -= quantidade;
        System.out.println("Retiradas " + quantidade + " unidade(s) de " + nome + ". Estoque restante: " + estoque);
    }
}
