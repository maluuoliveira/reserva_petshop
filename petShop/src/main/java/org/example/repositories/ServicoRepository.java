package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.entities.Servico;
import org.example.enuns.TipoServico;

import java.math.BigDecimal;
import java.nio.file.Path;

public class ServicoRepository extends JsonRepository<Servico> {
    public ServicoRepository() {
        this(Path.of("data", "servicos.json"));
    }

    public ServicoRepository(Path arquivo) {
        super(arquivo);
    }

    @Override
    protected String idDe(Servico s) {
        return s.getId();
    }

    @Override
    protected ObjectNode paraJson(Servico s) {
        ObjectNode n = mapper.createObjectNode();
        n.put("id", s.getId());
        n.put("nome", s.getNome());
        n.put("tempoMedio", s.getTempoMedio());
        n.put("tipo", s.getTipo() == null ? null : s.getTipo().name());
        BigDecimal valor = s.getValor();
        n.put("valor", valor == null ? null : valor.toPlainString());
        return n;
    }

    @Override
    protected Servico deJson(JsonNode n) {
        Servico s = new Servico(texto(n, "nome"), texto(n, "tempoMedio"), n.hasNonNull("tipo") ? TipoServico.valueOf(n.get("tipo").asText()) : null, n.hasNonNull("valor") ? new BigDecimal(n.get("valor").asText()) : null);
        s.setId(texto(n, "id"));
        return s;
    }

    private static String texto(JsonNode n, String k) {
        return n.hasNonNull(k) ? n.get(k).asText() : null;
    }

}
