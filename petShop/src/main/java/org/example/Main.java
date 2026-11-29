package org.example;

import org.example.auxiliares.Cpf;
import org.example.auxiliares.Email;
import org.example.entities.*;
import org.example.enuns.*;
import org.example.repositories.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner IN = new Scanner(System.in);
    private static final TutorRepository TUTORES = new TutorRepository();
    private static final PetRepository PETS = new PetRepository();
    private static final ProfissionalRepository PROFISSIONAIS = new ProfissionalRepository();
    private static final ServicoRepository SERVICOS = new ServicoRepository();
    private static final RecintoRepository RECINTOS = new RecintoRepository();
    private static final AgendamentoRepository AGENDAMENTOS = new AgendamentoRepository();

    public static void main(String[] args) {
        boolean executando = true;
        while (executando) {
            System.out.println("\n=== PET SHOP ===");
            System.out.println("1 - Cadastrar profissional\n2 - Cadastrar tutor\n3 - Cadastrar pet\n4 - Cadastrar serviço\n5 - Cadastrar recinto\n6 - Criar agendamento\n7 - Consultar/listar cadastros\n8 - Finalizar agendamento\n0 - Sair");
            int opcao = inteiro("Selecione um serviço: ");
            try {
                switch (opcao) {
                    case 1 -> cadastrarProfissional();
                    case 2 -> cadastrarTutor();
                    case 3 -> cadastrarPet();
                    case 4 -> cadastrarServico();
                    case 5 -> cadastrarRecinto();
                    case 6 -> criarAgendamento();
                    case 7 -> consultarCadastros();
                    case 8 -> finalizarAgendamento();
                    case 0 -> executando = false;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (RuntimeException e) {
                System.out.println("Não foi possível concluir a operação: " + e.getMessage());
            }
        }
        System.out.println("Até logo!");
    }

    private static void cadastrarProfissional() {
        TipoProfissional tipo = escolher(TipoProfissional.values(), "Tipo de profissional");
        if (tipo != TipoProfissional.VETERINARIO) {
            System.out.println("Esse tipo ainda não possui entidade concreta/repositório compatível. Atualmente é possível cadastrar veterinários.");
            return;
        }
        String nome = texto("Nome: ");
        Cpf cpf = new Cpf(texto("CPF: "));
        int idade = inteiro("Idade: ");
        String telefone = texto("Telefone: ");
        BigDecimal salario = decimal("Salário (mínimo R$ 1613,00): ");
        String crmv = texto("CRMV: ");
        Especializacao especializacao = escolher(Especializacao.values(), "Especialização");
        Veterinario vet = new Veterinario(nome, tipo, telefone, salario, idade, cpf,
                Formacao.MEDICINA_VETERINARIA, crmv, especializacao);
        PROFISSIONAIS.salvar(vet);
        System.out.println("Veterinário salvo. ID: " + vet.getId());
    }

    private static void cadastrarTutor() {
        Tutor tutor = new Tutor(texto("Nome: "), new Cpf(texto("CPF: ")),
                new Email(texto("E-mail (exemplo@dominio.com): ")), texto("Telefone: "), List.of());
        TUTORES.salvar(tutor);
        System.out.println("Tutor salvo. ID: " + tutor.getId());
    }

    private static void cadastrarPet() {
        List<Tutor> tutores = TUTORES.listar();
        if (tutores.isEmpty()) { System.out.println("Cadastre um tutor antes do pet."); return; }
        System.out.println("Selecione o Tutor:");
        Tutor tutor = selecionarRegistro(tutores, t -> t.getId() + " | " + t.getNome());
        String nome = texto("Nome do pet: ");
        Integer idade = inteiro("Idade: ");
        TemperamentoPetEnum temperamento = escolher(TemperamentoPetEnum.values(), "Temperamento");
        PortePetEnum porte = escolher(PortePetEnum.values(), "Porte");
        Especie especie = escolher(Especie.values(), "Espécie");
        String descricao = especie == Especie.OUTRO ? texto("Descreva a espécie: ") : null;
        Pet pet = new Pet(nome, idade, temperamento, porte, especie, descricao, tutor);
        PETS.salvar(pet);
        System.out.println("Pet salvo. ID: " + pet.getId());
    }

    private static void cadastrarServico() {
        Servico servico = new Servico(texto("Nome do serviço: "), texto("Tempo médio (ex.: 30 min): "),
                escolher(TipoServico.values(), "Tipo de serviço"), decimal("Valor: "));
        SERVICOS.salvar(servico);
        System.out.println("Serviço salvo. ID: " + servico.getId());
    }

    private static void cadastrarRecinto() {
        Recinto recinto = new Recinto(escolher(TipoRecinto.values(), "Tipo de recinto"));
        RECINTOS.salvar(recinto);
        System.out.println("Recinto salvo. ID: " + recinto.getId());
    }

    private static void criarAgendamento() {
        List<Pet> pets = PETS.listar();
        List<Profissional> profissionais = PROFISSIONAIS.listar();
        List<Servico> servicos = SERVICOS.listar();
        List<Recinto> recintos = RECINTOS.listar();
        if (pets.isEmpty() || profissionais.isEmpty() || servicos.isEmpty() || recintos.isEmpty()) {
            System.out.println("Cadastre ao menos um pet, profissional, serviço e recinto antes de agendar."); return;
        }
        System.out.println("Selecione o pet:");
        Pet pet = selecionarRegistro(pets, p -> p.getId() + " | " + p.getNome());
        System.out.println("Selecione o profissional:");
        Profissional profissional = selecionarRegistro(profissionais, p -> p.getId() + " | " + p.getNome());
        System.out.println("Selecione o serviço:");
        Servico servico = selecionarRegistro(servicos, s -> s.getId() + " | " + s.getNome() + " (" + s.getTipo() + ")");
        System.out.println("Selecione o recinto:");
        Recinto recinto = selecionarRegistro(recintos, r -> r.getId() + " | " + r.getTipo() + " | " + r.getStatus());
        Agendamento agendamento = new Agendamento(servico, recinto, profissional, pet);
        agendamento.confirmarAgendamento(agendamento);
        AGENDAMENTOS.salvar(agendamento);
        if (recinto.getStatus() == StatusRecinto.OCUPADO) RECINTOS.atualizar(recinto);
        System.out.println("Agendamento marcado. ID: " + agendamento.getId());
    }

    private static void finalizarAgendamento() {
        List<Agendamento> ativos = AGENDAMENTOS.buscarPorStatus(StatusAgendamento.MARCADO);
        if (ativos.isEmpty()) { System.out.println("Não há agendamentos marcados."); return; }
        Agendamento agendamento = selecionarRegistro(ativos,
                a -> a.getId() + " | " + a.getPet().getNome() + " | " + a.getServico().getNome());
        agendamento.finalizarAgendamento();
        AGENDAMENTOS.atualizar(agendamento);
        if (agendamento.getPet().getTemperamento() == TemperamentoPetEnum.REATIVO)
            RECINTOS.atualizar(agendamento.getRecinto());
        System.out.println("Agendamento finalizado.");
    }

    private static void consultarCadastros() {
        System.out.println("1-Tutores  2-Pets  3-Profissionais  4-Serviços  5-Recintos  6-Agendamentos");
        switch (inteiro("O que deseja consultar? ")) {
            case 1 -> TUTORES.listar().forEach(t -> System.out.println(t.getId() + " | " + t.getNome() + " | CPF " + (t.getCpf() == null ? "-" : t.getCpf().valor())));
            case 2 -> PETS.listar().forEach(p -> System.out.println(p.getId() + " | " + p.getNome() + " | tutor " + (p.getTutor() == null ? "-" : p.getTutor().getNome())));
            case 3 -> PROFISSIONAIS.listar().forEach(p -> System.out.println(p.getId() + " | " + p.getNome() + " | " + p.getTipoProfissional() + " | CPF " + (p.getCpf() == null ? "-" : p.getCpf().valor())));
            case 4 -> SERVICOS.listar().forEach(s -> System.out.println(s.getId() + " | " + s.getNome() + " | " + s.getTipo() + " | R$ " + s.getValor()));
            case 5 -> RECINTOS.listar().forEach(r -> System.out.println(r.getId() + " | " + r.getTipo() + " | " + r.getStatus()));
            case 6 -> listarAgendamentos();
            default -> System.out.println("Opção inválida.");
        }
    }

    private static void listarAgendamentos() {
        List<Agendamento> agendamentos = AGENDAMENTOS.listar();
        if (agendamentos.isEmpty()) {
            System.out.println("Nenhum agendamento cadastrado.");
            return;
        }
        for (Agendamento a : agendamentos) {
            System.out.println("\n--- Agendamento ---");
            System.out.println("ID: " + a.getId());
            System.out.println("Status: " + a.getStatus());
            System.out.println("Pet: " + a.getPet().getNome());
            System.out.println("Tutor: " + (a.getPet().getTutor() == null ? "não informado" : a.getPet().getTutor().getNome()));
            System.out.println("Serviço: " + a.getServico().getNome() + " (" + a.getServico().getTipo() + ")");
            System.out.println("Profissional: " + a.getProfissional().getNome());
            System.out.println("Recinto: " + a.getRecinto().getTipo() + " (" + a.getRecinto().getStatus() + ")");
            System.out.println("Início: " + (a.getInicio() == null ? "não iniciado" : a.getInicio()));
            System.out.println("Fim: " + (a.getFim() == null ? "em aberto" : a.getFim()));
        }
    }

    private static <E extends Enum<E>> E escolher(E[] valores, String titulo) {
        while (true) {
            System.out.println(titulo + ":");
            for (int i = 0; i < valores.length; i++) System.out.println((i + 1) + " - " + valores[i]);
            int escolha = inteiro("Selecione: ");
            if (escolha >= 1 && escolha <= valores.length) return valores[escolha - 1];
            System.out.println("Opção inválida.");
        }
    }

    private interface Rotulo<T> { String formatar(T item); }
    private static <T> T selecionarRegistro(List<T> itens, Rotulo<T> rotulo) {
        for (int i = 0; i < itens.size(); i++) System.out.println((i + 1) + " - " + rotulo.formatar(itens.get(i)));
        while (true) {
            int escolha = inteiro("Selecione: ");
            if (escolha >= 1 && escolha <= itens.size()) return itens.get(escolha - 1);
            System.out.println("Opção inválida.");
        }
    }

    private static String texto(String prompt) { System.out.print(prompt); return IN.nextLine().trim(); }
    private static int inteiro(String prompt) {
        while (true) { try { return Integer.parseInt(texto(prompt)); } catch (NumberFormatException e) { System.out.println("Informe um número inteiro válido."); } }
    }
    private static BigDecimal decimal(String prompt) {
        while (true) { try { return new BigDecimal(texto(prompt).replace(',', '.')); } catch (NumberFormatException e) { System.out.println("Informe um valor numérico válido."); } }
    }
}
