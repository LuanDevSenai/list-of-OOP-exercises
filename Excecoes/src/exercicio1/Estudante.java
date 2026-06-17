package exercicio1;

public class Estudante {
    private String nome;
    private int creditosMatriculados;

    public Estudante(String nome) {
        this.nome = nome;
        this.creditosMatriculados = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getCreditosMatriculados() {
        return creditosMatriculados;
    }

    public void matricular(int creditos) throws CreditLimitException {
        int novoTotal = creditosMatriculados + creditos;
        if (novoTotal > 30) {
            throw new CreditLimitException(novoTotal);
        }
        creditosMatriculados = novoTotal;
        System.out.println(nome + " matriculado em " + creditos + " créditos. Total: " + creditosMatriculados);
    }
}
