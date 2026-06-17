package exercicio3;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String nomeProduto, int estoque, int solicitado) {
        super("Estoque insuficiente para \"" + nomeProduto
                + "\" | Disponível: " + estoque
                + " | Solicitado: " + solicitado);
    }
}
