package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.entities.Recinto;
import org.example.enuns.TipoRecinto;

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
        n.put("status", r.getStatus());
        return n;
    }

    @Override
    protected Recinto deJson(JsonNode n) {
        Recinto r = new Recinto(n.hasNonNull("tipo") ? TipoRecinto.valueOf(n.get("tipo").asText()) : null, n.hasNonNull("status") ? n.get("status").asText() : null);
        r.setId(n.path("id").asText());
        return r;
    }
}
