import java.util.ArrayList;

import contas.ContaBancaria;
import contas.ContaCorrente;
import contas.ContaPoupanca;
import contas.ContaSalario;
import ecommerce.Monitor;
import ecommerce.Mouse;
import ecommerce.Notebook;
import ecommerce.Produto;
import ecommerce.Teclado;
import funcionarios.Desenvolvedor;
import funcionarios.Estagiario;
import funcionarios.Funcionario;
import funcionarios.Gerente;
import veiculos.Caminhao;
import veiculos.Carro;
import veiculos.Moto;
import veiculos.Veiculo;

public class App {
    public static void main(String[] args) {
        exercicio1Veiculos();
        exercicio2Funcionarios();
        exercicio3Contas();
        exercicio4Ecommerce();
    }

    private static void exercicio1Veiculos() {
        System.out.println("=== Exercício 1: Sistema de Veículos ===\n");

        ArrayList<Veiculo> veiculos = new ArrayList<>();
        veiculos.add(new Carro("ABC-1234", "Toyota", "Corolla", 2022, 4));
        veiculos.add(new Moto("DEF-5678", "Honda", "CB 500", 2021, 500));
        veiculos.add(new Caminhao("GHI-9012", "Volvo", "FH 540", 2020, 25.0));

        for (Veiculo veiculo : veiculos) {
            System.out.println("Tipo: " + veiculo.tipoDeVeiculo());
            veiculo.exibirDados();
            System.out.println();
        }
    }

    private static void exercicio2Funcionarios() {
        System.out.println("=== Exercício 2: Sistema de Funcionários ===\n");

        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Ana Silva", "111.222.333-44", 8000, 2000));
        funcionarios.add(new Desenvolvedor("Bruno Costa", "555.666.777-88", 6000, 10, 50));
        funcionarios.add(new Estagiario("Carla Souza", "999.888.777-66", 1500));

        for (Funcionario funcionario : funcionarios) {
            funcionario.exibirDados();
            System.out.println();
        }
    }

    private static void exercicio3Contas() {
        System.out.println("=== Exercício 3: Sistema de Contas Bancárias ===\n");

        ArrayList<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaCorrente("1001", "João", 500, 15));
        contas.add(new ContaPoupanca("2002", "Maria", 1000, 0.005));
        contas.add(new ContaSalario("3003", "Pedro", 2500, "TechCorp"));

        for (ContaBancaria conta : contas) {
            System.out.println("Tipo: " + conta.tipoDeConta());
            conta.depositar(1000);
            conta.exibirDados();

            if (conta instanceof ContaPoupanca poupanca) {
                poupanca.aplicarRendimento();
            } else if (conta instanceof ContaCorrente corrente) {
                corrente.descontarTaxa();
            }

            System.out.println();
        }
    }

    private static void exercicio4Ecommerce() {
        System.out.println("=== Exercício 4: Sistema E-commerce ===\n");

        ArrayList<Produto> carrinho = new ArrayList<>();
        carrinho.add(new Monitor("TechStore", 1299.99, "Samsung", 45, "Bivolt", "12 meses",
                "HDMI, DisplayPort", 27, "4K", 144));
        carrinho.add(new Notebook("TechStore", 4599.99, "Dell", 65, "Bivolt", "24 meses",
                "Wi-Fi, Bluetooth", "Intel i7", 16, "512GB SSD"));
        carrinho.add(new Teclado("TechStore", 349.99, "Logitech", "Plástico", "PC, Mac",
                850, "Compacto", "ABNT2", true, true));
        carrinho.add(new Mouse("TechStore", 199.99, "Razer", "Plástico", "PC", 96,
                "Portátil", "Óptico", true));

        double total = 0;
        for (Produto produto : carrinho) {
            System.out.println(produto.getDescricao());
            System.out.println();
            total += produto.getPreco();
        }

        System.out.println("Preço total da compra: R$ " + String.format("%.2f", total));
    }
}
