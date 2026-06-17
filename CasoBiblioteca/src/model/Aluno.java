package model;

public class Aluno extends Usuario {
    private int idade;
    private String curso;
    private String matricula;

    public Aluno(String codigo, String nome, int idade, String curso, String matricula) {
        super(codigo, nome);
        this.idade = idade;
        this.curso = curso;
        this.matricula = matricula;
    }

    @Override
    public int getPrazoDevolucaoDias() {
        return 7;
    }

    @Override
    public String exibirInformacoes() {
        return "[Aluno] Código: " + codigo
                + " | Nome: " + nome
                + " | Idade: " + idade
                + " | Curso: " + curso
                + " | Matrícula: " + matricula;
    }
}
