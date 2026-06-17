import exercicio1.Estudante;
import exercicio2.InvalidUsernameException;
import exercicio2.ValidadorUsuario;
import exercicio2.WeakPasswordException;
import exercicio3.Produto;

public class App {
    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
    }

    private static void exercicio1() {
        System.out.println("=== Exercício 1: Limite de Créditos Acadêmicos ===\n");

        Estudante estudante = new Estudante("João Silva");
        int[] creditosTurmas = {10, 15, 8, 5};

        for (int creditos : creditosTurmas) {
            try {
                estudante.matricular(creditos);
            } catch (exercicio1.CreditLimitException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        System.out.println("Créditos finais: " + estudante.getCreditosMatriculados());
        System.out.println();
    }

    private static void exercicio2() {
        System.out.println("=== Exercício 2: Validação de Cadastro de Usuário ===\n");

        String[][] tentativas = {
                {"Ana", "abc12345"},
                {"Pedro", "senha12"},
                {"Maria", "abcdefgh"},
                {"Carlos", "Senha@123"}
        };

        for (String[] par : tentativas) {
            String nome = par[0];
            String senha = par[1];
            System.out.println("Tentativa: " + nome + " / " + senha);
            try {
                ValidadorUsuario.validar(nome, senha);
            } catch (InvalidUsernameException | WeakPasswordException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void exercicio3() {
        System.out.println("=== Exercício 3: Controle de Estoque de Produto ===\n");

        Produto produto = new Produto("Notebook Gamer", 5);
        produto.retirar(2);
        produto.retirar(2);
        produto.retirar(2);
    }
}
