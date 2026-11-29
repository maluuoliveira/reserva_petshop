package org.example.entities;

import org.example.auxiliares.Cpf;
import org.example.enuns.Especializacao;
import org.example.interfaces.profissional.ContratoProfissionalFormadoInterface;
import org.example.enuns.Formacao;
import org.example.enuns.TipoProfissional;

import java.math.BigDecimal;
import java.util.UUID;

public class Veterinario extends Profissional implements ContratoProfissionalFormadoInterface {
    private String id = UUID.randomUUID().toString();
    public String getId() { return id; }
    public void setId(String id) { if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório"); this.id = id; }

    private String crmv;
    private Especializacao especializacao;

    public Veterinario(String nome, TipoProfissional tipoProfissional, String telefone, BigDecimal salario,
                       Integer idade, Cpf cpf, Formacao formacao, String crmv, Especializacao especializacao) {
        super(nome, tipoProfissional, telefone, salario, idade, cpf, validaFormacaoCirurgiao(formacao));
        if (tipoProfissional != TipoProfissional.VETERINARIO) throw new IllegalArgumentException("Tipo deve ser VETERINARIO");
        verificaCrmvInvalido(crmv);
        this.crmv = crmv;
        this.especializacao = especializacao;
        if (especializacao == null) throw new IllegalArgumentException("Especialização é obrigatória");
    }

    @Override
    public Formacao validaFormacao(Formacao formacao) {
        return validaFormacaoCirurgiao(formacao);
    }

    private static Formacao validaFormacaoCirurgiao(Formacao formacao) {
        if (!Formacao.MEDICINA_VETERINARIA.equals(formacao)) {
            System.out.println("Não é possivel cadastrar um veterinário sem formação em " + Formacao.MEDICINA_VETERINARIA.name());
            throw new
                IllegalArgumentException(
                        "Não é possivel cadastrar um veterinário sem formação em " + Formacao.MEDICINA_VETERINARIA.name()
            );
        }
        return formacao;
    }

    private void verificaCrmvInvalido(String crmv) {
         if (crmv == null || crmv.isBlank()) throw new IllegalArgumentException("CRMV é obrigatório");
    }

    /// Getters e Setters
    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        verificaCrmvInvalido(crmv);
        this.crmv = crmv;
    }

    public Especializacao getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(Especializacao especializacao) {
        if (especializacao == null) throw new IllegalArgumentException("Especialização é obrigatória");
        this.especializacao = especializacao;
    }
}
