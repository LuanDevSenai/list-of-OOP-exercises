package model;

public abstract class Usuario {
    protected String codigo;
    protected String nome;

    public Usuario(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public abstract int getPrazoDevolucaoDias();

    public abstract String exibirInformacoes();
}
