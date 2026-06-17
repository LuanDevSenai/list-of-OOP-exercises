package exercicio2;

public class WeakPasswordException extends Exception {
    public WeakPasswordException(String motivo) {
        super("Senha fraca: " + motivo);
    }
}
