package org.example.entities;

import org.example.auxiliares.Cpf;
import org.example.enuns.Formacao;
import org.example.enuns.TipoProfissional;
import org.example.interfaces.profissional.ContratoProfissional;

import java.math.BigDecimal;
import jakarta.persistence.*;
import org.example.persistence.CpfConverter;

@Entity
@Table(name = "profissionais")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_entidade")
public abstract class Profissional implements ContratoProfissional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    protected Long id;
    protected String nome;

    @Convert(converter = CpfConverter.class)
    protected Cpf cpf;

    protected Integer idade;
    protected String telefone;
    protected BigDecimal salario;

    @Column(name = "tipo_profissional")
    @Enumerated(EnumType.STRING)
    protected TipoProfissional tipoProfissional;

    @Enumerated(EnumType.STRING)
    protected Formacao formacao;

    public static final BigDecimal SALARIO_MINIMO = new BigDecimal("1613.00");

    public Profissional(String nome, TipoProfissional tipoProfissional, String telefone, BigDecimal salario, Integer idade, Cpf cpf, Formacao formacao) {
        this.nome = nome;
        this.tipoProfissional = tipoProfissional;
        this.telefone = telefone;
        validaSalario(salario);
        this.salario = salario;
        this.idade = idade;
        this.cpf = cpf;
        this.formacao = formacao;
    }

    public Profissional() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public BigDecimal getSalario() { return salario;}

    public TipoProfissional getTipoProfissional() {
        return tipoProfissional;
    }

    public void setTipoProfissional(TipoProfissional tipoProfissional) {
        this.tipoProfissional = tipoProfissional;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Cpf getCpf() {
        return cpf;
    }

    public void setCpf(Cpf cpf) {
        this.cpf = cpf;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Formacao getFormacao() {
        return formacao;
    }

    public void setFormacao(Formacao formacao) {
        this.formacao = formacao;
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
}
