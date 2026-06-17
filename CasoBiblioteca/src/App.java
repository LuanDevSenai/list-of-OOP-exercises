import java.util.Scanner;

import model.Aluno;
import model.Audiobook;
import model.Ebook;
import model.LivroFisico;
import model.Professor;
import service.BibliotecaService;

public class App {
    private static final BibliotecaService biblioteca = new BibliotecaService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregarDadosExemplo();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> removerLivro();
                case 3 -> biblioteca.listarLivros();
                case 4 -> cadastrarUsuario();
                case 5 -> removerUsuario();
                case 6 -> biblioteca.listarUsuarios();
                case 7 -> realizarEmprestimo();
                case 8 -> registrarDevolucao();
                case 9 -> biblioteca.listarEmprestimosAtivos();
                case 10 -> consultarHistorico();
                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("=== Biblioteca Municipal ===");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Remover livro");
        System.out.println("3 - Listar livros");
        System.out.println("4 - Cadastrar usuário");
        System.out.println("5 - Remover usuário");
        System.out.println("6 - Listar usuários");
        System.out.println("7 - Realizar empréstimo");
        System.out.println("8 - Registrar devolução");
        System.out.println("9 - Listar empréstimos ativos");
        System.out.println("10 - Consultar histórico de usuário");
        System.out.println("0 - Sair");
    }

    private static void cadastrarLivro() {
        System.out.println("\nTipo de livro:");
        System.out.println("1 - Físico");
        System.out.println("2 - E-book");
        System.out.println("3 - Audiobook");
        int tipo = lerInt("Opção: ");

        System.out.print("Código (Enter para gerar): ");
        String codigo = scanner.nextLine().trim();
        if (codigo.isEmpty()) {
            codigo = biblioteca.gerarCodigoLivro();
            System.out.println("Código gerado: " + codigo);
        }

        System.out.print("Título: ");
        String titulo = scanner.nextLine().trim();
        System.out.print("Autor: ");
        String autor = scanner.nextLine().trim();

        switch (tipo) {
            case 1 -> {
                int paginas = lerInt("Número de páginas: ");
                int estante = lerInt("Número da estante: ");
                biblioteca.cadastrarLivro(new LivroFisico(codigo, titulo, autor, paginas, estante));
            }
            case 2 -> {
                int paginas = lerInt("Número de páginas: ");
                System.out.print("Link de download: ");
                String link = scanner.nextLine().trim();
                biblioteca.cadastrarLivro(new Ebook(codigo, titulo, autor, paginas, link));
            }
            case 3 -> {
                int duracao = lerInt("Duração (minutos): ");
                System.out.print("Narrador: ");
                String narrador = scanner.nextLine().trim();
                biblioteca.cadastrarLivro(new Audiobook(codigo, titulo, autor, duracao, narrador));
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void removerLivro() {
        System.out.print("Código do livro: ");
        biblioteca.removerLivro(scanner.nextLine().trim());
    }

    private static void cadastrarUsuario() {
        System.out.println("\nTipo de usuário:");
        System.out.println("1 - Aluno");
        System.out.println("2 - Professor");
        int tipo = lerInt("Opção: ");

        System.out.print("Código (Enter para gerar): ");
        String codigo = scanner.nextLine().trim();
        if (codigo.isEmpty()) {
            codigo = biblioteca.gerarCodigoUsuario();
            System.out.println("Código gerado: " + codigo);
        }

        System.out.print("Nome completo: ");
        String nome = scanner.nextLine().trim();

        switch (tipo) {
            case 1 -> {
                int idade = lerInt("Idade: ");
                System.out.print("Curso: ");
                String curso = scanner.nextLine().trim();
                System.out.print("Matrícula: ");
                String matricula = scanner.nextLine().trim();
                biblioteca.cadastrarUsuario(new Aluno(codigo, nome, idade, curso, matricula));
            }
            case 2 -> {
                System.out.print("Área de atuação: ");
                String area = scanner.nextLine().trim();
                System.out.print("Departamento: ");
                String dept = scanner.nextLine().trim();
                System.out.print("E-mail institucional: ");
                String email = scanner.nextLine().trim();
                biblioteca.cadastrarUsuario(new Professor(codigo, nome, area, dept, email));
            }
            default -> System.out.println("Tipo inválido.");
        }
    }

    private static void removerUsuario() {
        System.out.print("Código do usuário: ");
        biblioteca.removerUsuario(scanner.nextLine().trim());
    }

    private static void realizarEmprestimo() {
        System.out.print("Código do livro: ");
        String codigoLivro = scanner.nextLine().trim();
        System.out.print("Código do usuário: ");
        String codigoUsuario = scanner.nextLine().trim();
        biblioteca.realizarEmprestimo(codigoLivro, codigoUsuario);
    }

    private static void registrarDevolucao() {
        System.out.print("Código do livro: ");
        biblioteca.registrarDevolucao(scanner.nextLine().trim());
    }

    private static void consultarHistorico() {
        System.out.print("Código do usuário: ");
        biblioteca.consultarHistoricoUsuario(scanner.nextLine().trim());
    }

    private static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private static void carregarDadosExemplo() {
        biblioteca.cadastrarLivro(new LivroFisico("L0001", "Dom Casmurro", "Machado de Assis", 256, 12));
        biblioteca.cadastrarLivro(new LivroFisico("L0002", "O Cortiço", "Aluísio Azevedo", 320, 8));
        biblioteca.cadastrarLivro(new Ebook("L0003", "1984", "George Orwell", 416, "https://biblioteca.gov/ebook/1984"));
        biblioteca.cadastrarLivro(new Audiobook("L0004", "Harry Potter", "J.K. Rowling", 540, "Jim Dale"));

        biblioteca.cadastrarUsuario(new Aluno("U0001", "Lucas Mendes", 20, "Engenharia", "2024001"));
        biblioteca.cadastrarUsuario(new Professor("U0002", "Marina Silva", "Literatura", "Humanas", "marina@unisenai.edu.br"));
    }
}
