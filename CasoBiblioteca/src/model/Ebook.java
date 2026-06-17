package model;

public class Ebook extends Livro {
    private int numeroPaginas;
    private String linkDownload;

    public Ebook(String codigo, String titulo, String autor, int numeroPaginas, String linkDownload) {
        super(codigo, titulo, autor);
        this.numeroPaginas = numeroPaginas;
        this.linkDownload = linkDownload;
    }

    @Override
    public String exibirInformacoes() {
        return "[E-book] Código: " + codigo
                + " | Título: " + titulo
                + " | Autor: " + autor
                + " | Páginas: " + numeroPaginas
                + " | Download: " + linkDownload;
    }
}
