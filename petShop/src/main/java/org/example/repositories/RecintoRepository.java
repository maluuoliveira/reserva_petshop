package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.entities.Recinto;
import org.example.enuns.TipoRecinto;
import org.example.enuns.StatusRecinto;

import java.nio.file.Path;

public class RecintoRepository extends JsonRepository<Recinto> {
    public RecintoRepository() {
        this(Path.of("data", "recintos.json"));
    }

    public RecintoRepository(Path arquivo) {
        super(arquivo);
    }

    @Override
    protected String idDe(Recinto r) {
        return r.getId();
    }

    @Override
    protected ObjectNode paraJson(Recinto r) {
        ObjectNode n = mapper.createObjectNode();
        n.put("id", r.getId());
        n.put("tipo", r.getTipo() == null ? null : r.getTipo().name());
        n.put("status", r.getStatus() == null ? null : r.getStatus().name());
        return n;
    }

    @Override
    protected Recinto deJson(JsonNode n) {
        String statusJson = n.hasNonNull("status") ? n.get("status").asText() : "DISPONIVEL";
        StatusRecinto status = "LIVRE".equals(statusJson) ? StatusRecinto.DISPONIVEL : StatusRecinto.valueOf(statusJson);
        Recinto r = new Recinto(n.hasNonNull("tipo") ? TipoRecinto.valueOf(n.get("tipo").asText()) : null, status);
        r.setId(n.path("id").asText());
        return r;
    }
}
