package model;

public class Professor extends Usuario {
    private String areaAtuacao;
    private String departamento;
    private String emailInstitucional;

    public Professor(String codigo, String nome, String areaAtuacao, String departamento, String emailInstitucional) {
        super(codigo, nome);
        this.areaAtuacao = areaAtuacao;
        this.departamento = departamento;
        this.emailInstitucional = emailInstitucional;
    }

    @Override
    public int getPrazoDevolucaoDias() {
        return 15;
    }

    @Override
    public String exibirInformacoes() {
        return "[Professor] Código: " + codigo
                + " | Nome: " + nome
                + " | Área: " + areaAtuacao
                + " | Departamento: " + departamento
                + " | E-mail: " + emailInstitucional;
    }
}
