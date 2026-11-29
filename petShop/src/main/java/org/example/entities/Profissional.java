package org.example.entities;

import org.example.auxiliares.Cpf;
import org.example.enuns.Formacao;
import org.example.enuns.TipoProfissional;
import org.example.interfaces.profissional.ContratoProfissional;

import java.math.BigDecimal;
import java.util.UUID;

public abstract class Profissional implements ContratoProfissional {
    private String id = UUID.randomUUID().toString();

    public String getId() { return id; }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório");
        this.id = id;
    }

    protected String nome;
    protected Cpf cpf;
    protected Integer idade;
    protected String telefone;
    protected BigDecimal salario;
    protected TipoProfissional tipoProfissional;
    protected Formacao formacao;

    public static final BigDecimal SALARIO_MINIMO = new BigDecimal("1613.00");

    public Profissional(String nome, TipoProfissional tipoProfissional, String telefone, BigDecimal salario, Integer idade, Cpf cpf, Formacao formacao) {
        this.nome = obrigatorio(nome, "Nome");
        this.tipoProfissional = obrigatorio(tipoProfissional, "Tipo de profissional");
        this.telefone = obrigatorio(telefone, "Telefone");
        validaSalario(salario);
        this.salario = salario;
        setIdade(idade);
        this.cpf = obrigatorio(cpf, "CPF");
        this.formacao = obrigatorio(formacao, "Formação");
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = obrigatorio(telefone, "Telefone");
    }

    public BigDecimal getSalario() { return salario;}
    public void setSalario(BigDecimal salario) { validaSalario(salario); this.salario = salario; }

    public TipoProfissional getTipoProfissional() {
        return tipoProfissional;
    }

    public void setTipoProfissional(TipoProfissional tipoProfissional) {
        this.tipoProfissional = obrigatorio(tipoProfissional, "Tipo de profissional");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = obrigatorio(nome, "Nome");
    }

    public Cpf getCpf() {
        return cpf;
    }

    public void setCpf(Cpf cpf) {
        this.cpf = obrigatorio(cpf, "CPF");
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        if (idade == null || idade <= 0) throw new IllegalArgumentException("Idade do profissional deve ser maior que zero");
        this.idade = idade;
    }

    public Formacao getFormacao() {
        return formacao;
    }

    public void setFormacao(Formacao formacao) {
        this.formacao = obrigatorio(formacao, "Formação");
    }

    @Override
    public void definicaoSalarial (BigDecimal novoSalario) {
        validaSalario(novoSalario);

        int comparacao = novoSalario.compareTo(this.salario);

        if (comparacao > 0) {
            System.out.println(this.nome + " recebeu um aumento salarial");
        }else if (comparacao < 0){
            System.out.println(this.nome + " teve seu salário reduzido");
        }else{
            System.out.println(this.nome + " não teve reajuste salarial");
            return;
        }
        this.salario = novoSalario;
    }

    private void validaSalario (BigDecimal novoSalario) {
        if (novoSalario == null) {
            System.out.println("Sálario não pode ser null");
            throw new IllegalArgumentException("Salario não cadastrado");
        }
        if (novoSalario.compareTo(SALARIO_MINIMO) < 0) {
            System.out.println("O salario não pode ser menor do que o salário minimo.");
            throw new  IllegalArgumentException("O salario não pode ser menor do que o salário minimo.");
        }
    }
    private static <T> T obrigatorio(T valor, String campo) { if (valor == null) throw new IllegalArgumentException(campo + " é obrigatório"); return valor; }
    private static String obrigatorio(String valor, String campo) { if (valor == null || valor.isBlank()) throw new IllegalArgumentException(campo + " é obrigatório"); return valor.trim(); }
}
