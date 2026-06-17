package exercicio1;

public class CreditLimitException extends Exception {
    private static final int LIMITE_MAXIMO = 30;

    public CreditLimitException(int creditosSolicitados) {
        super("Limite de créditos excedido! Máximo permitido: " + LIMITE_MAXIMO
                + " | Total solicitado: " + creditosSolicitados);
    }
}
