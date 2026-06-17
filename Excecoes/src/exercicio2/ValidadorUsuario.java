package exercicio2;

public class ValidadorUsuario {
    public static void validar(String nome, String senha)
            throws InvalidUsernameException, WeakPasswordException {
        if (nome.length() < 5) {
            throw new InvalidUsernameException(nome);
        }
        if (senha.length() < 8) {
            throw new WeakPasswordException("deve ter pelo menos 8 caracteres.");
        }
        if (!senha.matches(".*\\d.*")) {
            throw new WeakPasswordException("deve conter ao menos um dígito.");
        }
        System.out.println("Cadastro válido para usuário: " + nome);
    }
}
