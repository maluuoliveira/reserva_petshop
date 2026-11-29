package org.example.entities;

import org.example.enuns.TipoServico;

import java.math.BigDecimal;
import java.util.UUID;

public class Servico {
    private String id = UUID.randomUUID().toString();

    public String getId() { return id; }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório");
        this.id = id;
    }

    private String nome;
    private String tempoMedio;
    private TipoServico tipo;
    private BigDecimal valor;

    public Servico(String nome, String tempoMedio, TipoServico tipo, BigDecimal valor) {
        setNome(nome); setTempoMedio(tempoMedio); setTipo(tipo); setValor(valor);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = obrigatorio(nome, "Nome do serviço");
    }

    public String getTempoMedio() {
        return tempoMedio;
    }

    public void setTempoMedio(String tempoMedio) {
        this.tempoMedio = obrigatorio(tempoMedio, "Tempo médio");
    }

    public TipoServico getTipo() {
        return tipo;
    }

    public void setTipo(TipoServico tipo) {
        if (tipo == null) throw new IllegalArgumentException("Tipo de serviço é obrigatório"); this.tipo = tipo;
    }

    public void setValor(BigDecimal valor) {
        if (valor == null || valor.signum() < 0) throw new IllegalArgumentException("Valor deve ser zero ou maior"); this.valor = valor;
    }

    public BigDecimal getValor() {
        return valor;
    }
    private static String obrigatorio(String valor, String campo) { if (valor == null || valor.isBlank()) throw new IllegalArgumentException(campo + " é obrigatório"); return valor.trim(); }
}
