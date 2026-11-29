package org.example;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.Scanner;
import org.example.auxiliares.Cpf;
import org.example.entities.Profissional;
import org.example.entities.Veterinario;
import org.example.enuns.Especializacao;
import org.example.enuns.Formacao;
import org.example.enuns.TipoProfissional;
import org.example.repositories.ProfissionalRepository;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Path PASTA_DEMO = Path.of("data", "demo");

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ProfissionalRepository repositorio = new ProfissionalRepository();
        System.out.println("=== Cadastro de veterinário ===");
        try {
            System.out.print("Nome: ");
            String nome = entrada.nextLine();
            System.out.print("CPF (11 dígitos): ");
            Cpf cpf = new Cpf(entrada.nextLine());
            System.out.print("Idade: ");
            int idade = Integer.parseInt(entrada.nextLine());
            System.out.print("Telefone: ");
            String telefone = entrada.nextLine();
            System.out.print("Salário: ");
            BigDecimal salario = new BigDecimal(entrada.nextLine().replace(',', '.'));
            System.out.print("CRMV: ");
            String crmv = entrada.nextLine();
            Especializacao especializacao = escolherEspecializacao(entrada);

            Veterinario veterinario = new Veterinario(nome, TipoProfissional.VETERINARIO,
                    telefone, salario, idade, cpf, Formacao.MEDICINA_VETERINARIA,
                    crmv, especializacao);
            repositorio.salvar(veterinario);
            System.out.println("Veterinário cadastrado. ID: " + veterinario.getId());

            System.out.println("\n=== Busca de veterinário por CPF ===");
            System.out.print("CPF para buscar: ");
            Profissional encontrado = repositorio.buscarPorCpf(entrada.nextLine()).orElse(null);
            if (encontrado instanceof Veterinario v) {
                System.out.println("Encontrado: " + v.getNome() + " | CRMV: " + v.getCrmv()
                        + " | Especialização: " + v.getEspecializacao());
            } else {
                System.out.println("Veterinário não encontrado.");
            }
        } catch (RuntimeException e) {
            System.out.println("Não foi possível concluir a demonstração: " + e.getMessage());
        }
    }

    private static Especializacao escolherEspecializacao(Scanner entrada) {
        while (true) {
            System.out.println("Especialização (1 - CIRURGIAO, 2 - CLINICO_GERAL): ");
            String opcao = entrada.nextLine();
            if ("1".equals(opcao)) return Especializacao.CIRURGIAO;
            if ("2".equals(opcao)) return Especializacao.CLINICO_GERAL;
            System.out.println("Opção inválida.");
        }
    }
}
