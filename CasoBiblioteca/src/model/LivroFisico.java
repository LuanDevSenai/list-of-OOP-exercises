package model;

public class LivroFisico extends Livro {
    private int numeroPaginas;
    private int numeroEstante;

    public LivroFisico(String codigo, String titulo, String autor, int numeroPaginas, int numeroEstante) {
        super(codigo, titulo, autor);
        this.numeroPaginas = numeroPaginas;
        this.numeroEstante = numeroEstante;
    }

    @Override
    public String exibirInformacoes() {
        return "[Livro Físico] Código: " + codigo
                + " | Título: " + titulo
                + " | Autor: " + autor
                + " | Páginas: " + numeroPaginas
                + " | Estante: " + numeroEstante
                + " | Disponível: " + (disponivel ? "Sim" : "Não");
    }
}
