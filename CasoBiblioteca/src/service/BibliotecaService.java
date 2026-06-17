package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Emprestimo;
import model.Livro;
import model.LivroFisico;
import model.Usuario;

public class BibliotecaService {
    private final ArrayList<Livro> livros = new ArrayList<>();
    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private final ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    private int contadorCodigoLivro = 1;
    private int contadorCodigoUsuario = 1;

    public String gerarCodigoLivro() {
        return "L" + String.format("%04d", contadorCodigoLivro++);
    }

    public String gerarCodigoUsuario() {
        return "U" + String.format("%04d", contadorCodigoUsuario++);
    }

    public void cadastrarLivro(Livro livro) {
        if (buscarLivroPorCodigo(livro.getCodigo()).isPresent()) {
            System.out.println("Erro: já existe livro com esse código.");
            return;
        }
        livros.add(livro);
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void removerLivro(String codigo) {
        Optional<Livro> livro = buscarLivroPorCodigo(codigo);
        if (livro.isEmpty()) {
            System.out.println("Erro: livro não encontrado.");
            return;
        }
        if (emprestimos.stream().anyMatch(e -> e.isAtivo() && e.getCodigoLivro().equals(codigo))) {
            System.out.println("Erro: livro possui empréstimo ativo.");
            return;
        }
        livros.remove(livro.get());
        System.out.println("Livro removido com sucesso!");
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        System.out.println("\n--- Acervo da Biblioteca ---");
        for (Livro livro : livros) {
            System.out.println(livro.exibirInformacoes());
        }
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuarioPorCodigo(usuario.getCodigo()).isPresent()) {
            System.out.println("Erro: já existe usuário com esse código.");
            return;
        }
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso!");
    }

    public void removerUsuario(String codigo) {
        Optional<Usuario> usuario = buscarUsuarioPorCodigo(codigo);
        if (usuario.isEmpty()) {
            System.out.println("Erro: usuário não encontrado.");
            return;
        }
        if (emprestimos.stream().anyMatch(e -> e.isAtivo() && e.getCodigoUsuario().equals(codigo))) {
            System.out.println("Erro: usuário possui empréstimos ativos.");
            return;
        }
        usuarios.remove(usuario.get());
        System.out.println("Usuário removido com sucesso!");
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("\n--- Usuários Cadastrados ---");
        for (Usuario usuario : usuarios) {
            System.out.println(usuario.exibirInformacoes());
        }
    }

    public void realizarEmprestimo(String codigoLivro, String codigoUsuario) {
        Optional<Livro> livroOpt = buscarLivroPorCodigo(codigoLivro);
        Optional<Usuario> usuarioOpt = buscarUsuarioPorCodigo(codigoUsuario);

        if (livroOpt.isEmpty()) {
            System.out.println("Erro: livro não encontrado.");
            return;
        }
        if (usuarioOpt.isEmpty()) {
            System.out.println("Erro: usuário não cadastrado.");
            return;
        }

        Livro livro = livroOpt.get();
        Usuario usuario = usuarioOpt.get();

        if (!(livro instanceof LivroFisico)) {
            System.out.println("Erro: apenas livros físicos podem ser emprestados.");
            return;
        }
        if (!livro.isDisponivel()) {
            System.out.println("Erro: livro indisponível para empréstimo.");
            return;
        }
        if (usuarioTemEmprestimoAtrasado(codigoUsuario)) {
            System.out.println("Erro: usuário possui devolução em atraso.");
            return;
        }
        if (contarEmprestimosAtivos(codigoUsuario) >= 3) {
            System.out.println("Erro: limite de 3 livros emprestados atingido.");
            return;
        }

        LocalDate hoje = LocalDate.now();
        LocalDate devolucao = hoje.plusDays(usuario.getPrazoDevolucaoDias());
        emprestimos.add(new Emprestimo(codigoLivro, codigoUsuario, hoje, devolucao));
        livro.setDisponivel(false);

        System.out.println("Empréstimo realizado com sucesso!");
        System.out.println("Devolução prevista: " + devolucao);
    }

    public void registrarDevolucao(String codigoLivro) {
        Optional<Emprestimo> emprestimoOpt = emprestimos.stream()
                .filter(e -> e.isAtivo() && e.getCodigoLivro().equals(codigoLivro))
                .findFirst();

        if (emprestimoOpt.isEmpty()) {
            System.out.println("Erro: empréstimo ativo não encontrado para este livro.");
            return;
        }

        Emprestimo emprestimo = emprestimoOpt.get();
        LocalDate hoje = LocalDate.now();
        emprestimo.finalizar(hoje);

        buscarLivroPorCodigo(codigoLivro).ifPresent(l -> l.setDisponivel(true));

        System.out.println("Devolução registrada com sucesso!");
        if (emprestimo.foiDevolvidoComAtraso()) {
            System.out.println("Atenção: devolução realizada com atraso!");
        }
    }

    public void listarEmprestimosAtivos() {
        List<Emprestimo> ativos = emprestimos.stream().filter(Emprestimo::isAtivo).toList();
        if (ativos.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo.");
            return;
        }

        System.out.println("\n--- Empréstimos Ativos ---");
        for (Emprestimo e : ativos) {
            String titulo = buscarLivroPorCodigo(e.getCodigoLivro()).map(Livro::getTitulo).orElse("Desconhecido");
            String nome = buscarUsuarioPorCodigo(e.getCodigoUsuario()).map(Usuario::getNome).orElse("Desconhecido");
            String status = e.estaAtrasado() ? "EM ATRASO" : "Dentro do prazo";

            System.out.println("Livro: " + e.getCodigoLivro() + " - " + titulo);
            System.out.println("Usuário: " + e.getCodigoUsuario() + " - " + nome);
            System.out.println("Empréstimo: " + e.getDataEmprestimo());
            System.out.println("Devolução prevista: " + e.getDataDevolucaoPrevista());
            System.out.println("Status: " + status);
            System.out.println("---");
        }
    }

    public void consultarHistoricoUsuario(String codigoUsuario) {
        Optional<Usuario> usuarioOpt = buscarUsuarioPorCodigo(codigoUsuario);
        if (usuarioOpt.isEmpty()) {
            System.out.println("Erro: usuário não encontrado.");
            return;
        }

        List<Emprestimo> historico = emprestimos.stream()
                .filter(e -> e.getCodigoUsuario().equals(codigoUsuario))
                .toList();

        if (historico.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado para este usuário.");
            return;
        }

        System.out.println("\n--- Histórico de " + usuarioOpt.get().getNome() + " ---");
        for (Emprestimo e : historico) {
            String titulo = buscarLivroPorCodigo(e.getCodigoLivro()).map(Livro::getTitulo).orElse("Desconhecido");
            String situacao;

            if (e.isAtivo()) {
                situacao = e.estaAtrasado() ? "Ativo - EM ATRASO" : "Ativo - no prazo";
            } else if (e.foiDevolvidoComAtraso()) {
                situacao = "Finalizado - devolvido com atraso";
            } else {
                situacao = "Finalizado - devolvido no prazo";
            }

            System.out.println("Livro: " + e.getCodigoLivro() + " - " + titulo);
            System.out.println("Empréstimo: " + e.getDataEmprestimo());
            System.out.println("Previsto: " + e.getDataDevolucaoPrevista());
            if (e.getDataDevolucaoReal() != null) {
                System.out.println("Devolvido em: " + e.getDataDevolucaoReal());
            }
            System.out.println("Situação: " + situacao);
            System.out.println("---");
        }
    }

    private Optional<Livro> buscarLivroPorCodigo(String codigo) {
        return livros.stream().filter(l -> l.getCodigo().equals(codigo)).findFirst();
    }

    private Optional<Usuario> buscarUsuarioPorCodigo(String codigo) {
        return usuarios.stream().filter(u -> u.getCodigo().equals(codigo)).findFirst();
    }

    private int contarEmprestimosAtivos(String codigoUsuario) {
        return (int) emprestimos.stream()
                .filter(e -> e.isAtivo() && e.getCodigoUsuario().equals(codigoUsuario))
                .count();
    }

    private boolean usuarioTemEmprestimoAtrasado(String codigoUsuario) {
        return emprestimos.stream()
                .anyMatch(e -> e.isAtivo() && e.getCodigoUsuario().equals(codigoUsuario) && e.estaAtrasado());
    }
}
