package model;

import java.time.LocalDate;

public class Emprestimo {
    private String codigoLivro;
    private String codigoUsuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private boolean ativo;

    public Emprestimo(String codigoLivro, String codigoUsuario, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.codigoLivro = codigoLivro;
        this.codigoUsuario = codigoUsuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.ativo = true;
    }

    public String getCodigoLivro() {
        return codigoLivro;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void finalizar(LocalDate dataDevolucao) {
        this.dataDevolucaoReal = dataDevolucao;
        this.ativo = false;
    }

    public boolean estaAtrasado() {
        if (!ativo) {
            return false;
        }
        return LocalDate.now().isAfter(dataDevolucaoPrevista);
    }

    public boolean foiDevolvidoComAtraso() {
        return dataDevolucaoReal != null && dataDevolucaoReal.isAfter(dataDevolucaoPrevista);
    }
}
