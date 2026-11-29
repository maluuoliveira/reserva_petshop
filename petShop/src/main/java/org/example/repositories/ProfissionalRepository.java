package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.auxiliares.Cpf;
import org.example.entities.Profissional;
import org.example.entities.Veterinario;
import org.example.enuns.*;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.Optional;

/**
 * Repositório dos profissionais; inclui os campos próprios do Veterinario.
 */
public class ProfissionalRepository extends JsonRepository<Profissional> {
    public ProfissionalRepository() {
        this(Path.of("data", "profissionais.json"));
    }

    public ProfissionalRepository(Path arquivo) {
        super(arquivo);
    }

    @Override
    protected String idDe(Profissional p) {
        return p.getId();
    }

    @Override
    protected ObjectNode paraJson(Profissional p) {
        ObjectNode n = mapper.createObjectNode();
        n.put("id", p.getId());
        n.put("classe", p instanceof Veterinario ? "Veterinario" : "Profissional");
        n.put("nome", p.getNome());
        n.put("cpf", p.getCpf() == null ? null : p.getCpf().valor());
        n.put("idade", p.getIdade());
        n.put("telefone", p.getTelefone());
        n.put("salario", p.getSalario() == null ? null : p.getSalario().toPlainString());
        n.put("tipoProfissional", p.getTipoProfissional() == null ? null : p.getTipoProfissional().name());
        n.put("formacao", p.getFormacao() == null ? null : p.getFormacao().name());
        if (p instanceof Veterinario v) {
            n.put("crmv", v.getCrmv());
            n.put("especializacao", v.getEspecializacao() == null ? null : v.getEspecializacao().name());
        }
        return n;
    }

    @Override
    protected Profissional deJson(JsonNode n) {
        String nome = txt(n, "nome"), telefone = txt(n, "telefone");
        BigDecimal salario = n.hasNonNull("salario") ? new BigDecimal(txt(n, "salario")) : null;
        Integer idade = n.hasNonNull("idade") ? n.get("idade").asInt() : null;
        Cpf cpf = n.hasNonNull("cpf") ? new Cpf(txt(n, "cpf")) : null;
        TipoProfissional tipo = en(n, "tipoProfissional", TipoProfissional.class);
        Formacao form = en(n, "formacao", Formacao.class);
        Profissional p;
        if ("Veterinario".equals(txt(n, "classe")))
            p = new Veterinario(nome, tipo, telefone, salario, idade, cpf, form, txt(n, "crmv"), en(n, "especializacao", Especializacao.class));
        else
            throw new IllegalStateException("Tipo concreto de profissional não suportado no JSON: " + txt(n, "classe"));
        p.setId(txt(n, "id"));
        return p;
    }

    public Optional<Profissional> buscarPorCpf(String cpf) {
        String normal = cpf == null ? "" : cpf.replaceAll("\\D", "");
        return listar().stream().filter(p -> p.getCpf() != null && p.getCpf().valor().equals(normal)).findFirst();
    }

    private static String txt(JsonNode n, String k) {
        return n.hasNonNull(k) ? n.get(k).asText() : null;
    }

    private static <E extends Enum<E>> E en(JsonNode n, String k, Class<E> c) {
        return n.hasNonNull(k) ? Enum.valueOf(c, n.get(k).asText()) : null;
    }
}
