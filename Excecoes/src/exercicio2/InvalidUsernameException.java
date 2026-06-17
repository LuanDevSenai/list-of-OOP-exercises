package exercicio2;

public class InvalidUsernameException extends Exception {
    public InvalidUsernameException(String nome) {
        super("Nome de usuário inválido: \"" + nome + "\" deve ter pelo menos 5 caracteres.");
    }
}
