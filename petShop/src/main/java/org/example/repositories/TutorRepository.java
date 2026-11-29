package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.auxiliares.Cpf;
import org.example.auxiliares.Email;
import org.example.entities.Tutor;

import java.nio.file.Path;
import java.util.Optional;

public class TutorRepository extends JsonRepository<Tutor> {
    public TutorRepository() {
        this(Path.of("data", "tutores.json"));
    }

    public TutorRepository(Path arquivo) {
        super(arquivo);
    }

    @Override
    protected String idDe(Tutor tutor) {
        return tutor.getId();
    }

    @Override
    protected ObjectNode paraJson(Tutor t) {
        ObjectNode n = mapper.createObjectNode();
        n.put("id", t.getId());
        n.put("nome", t.getNome());
        n.put("cpf", t.getCpf() == null ? null : t.getCpf().valor());
        n.put("email", t.getEmail() == null ? null : t.getEmail().email());
        n.put("telefone", t.getTelefone());
        return n;
    }

    @Override
    protected Tutor deJson(JsonNode n) {
        Tutor t = new Tutor();
        t.setId(n.path("id").asText());
        t.setNome(texto(n, "nome"));
        if (!n.path("cpf").isNull() && n.hasNonNull("cpf")) t.setCpf(new Cpf(n.path("cpf").asText()));
        if (n.hasNonNull("email")) t.setEmail(new Email(n.path("email").asText()));
        t.setTelefone(texto(n, "telefone"));
        return t;
    }

    public Optional<Tutor> buscarPorCpf(String cpf) {
        String normalizado = cpf == null ? "" : cpf.replaceAll("\\D", "");
        return listar().stream().filter(t -> t.getCpf() != null && t.getCpf().valor().equals(normalizado)).findFirst();
    }

    private static String texto(JsonNode n, String campo) {
        return n.hasNonNull(campo) ? n.get(campo).asText() : null;
    }
}
