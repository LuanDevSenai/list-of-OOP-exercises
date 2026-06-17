package model;

public class Audiobook extends Livro {
    private int duracaoMinutos;
    private String narrador;

    public Audiobook(String codigo, String titulo, String autor, int duracaoMinutos, String narrador) {
        super(codigo, titulo, autor);
        this.duracaoMinutos = duracaoMinutos;
        this.narrador = narrador;
    }

    @Override
    public String exibirInformacoes() {
        return "[Audiobook] Código: " + codigo
                + " | Título: " + titulo
                + " | Autor: " + autor
                + " | Duração: " + duracaoMinutos + " min"
                + " | Narrador: " + narrador;
    }
}
