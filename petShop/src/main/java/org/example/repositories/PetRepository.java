package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.entities.Pet;
import org.example.entities.Tutor;
import org.example.enuns.*;

import java.nio.file.Path;
import java.util.Optional;

public class PetRepository extends JsonRepository<Pet> {
    private final TutorRepository tutores;

    public PetRepository() {
        this(Path.of("data", "pets.json"), new TutorRepository());
    }

    public PetRepository(Path arquivo, TutorRepository tutores) {
        super(arquivo);
        this.tutores = tutores;
    }

    @Override
    protected String idDe(Pet pet) {
        return pet.getId();
    }

    @Override
    protected ObjectNode paraJson(Pet p) {
        ObjectNode n = mapper.createObjectNode();
        n.put("id", p.getId());
        n.put("nome", p.getNome());
        if (p.getIdade() != null) n.put("idade", p.getIdade());
        put(n, "temperamento", p.getTemperamento());
        put(n, "porte", p.getPorte());
        put(n, "especie", p.getEspecie());
        n.put("descricaoEspecie", p.getDescricaoEspecie());
        n.put("tutorId", p.getTutor() == null ? null : p.getTutor().getId());
        return n;
    }

    @Override
    protected Pet deJson(JsonNode n) {
        Tutor tutor = n.hasNonNull("tutorId") ? tutores.buscarPorId(n.get("tutorId").asText()).orElse(null) : null;
        Pet p = new Pet(texto(n, "nome"), n.hasNonNull("idade") ? n.get("idade").asInt() : null,
                enun(n, "temperamento", TemperamentoPetEnum.class), enun(n, "porte", PortePetEnum.class),
                enun(n, "especie", Especie.class), texto(n, "descricaoEspecie"), tutor);
        p.setId(texto(n, "id"));
        return p;
    }

    public Optional<Pet> buscarPorNome(String nome) {
        return listar().stream().filter(p -> p.getNome() != null && p.getNome().equalsIgnoreCase(nome)).findFirst();
    }

    private void put(ObjectNode n, String key, Enum<?> value) {
        if (value == null) n.putNull(key);
        else n.put(key, value.name());
    }

    private static String texto(JsonNode n, String k) {
        return n.hasNonNull(k) ? n.get(k).asText() : null;
    }

    private static <E extends Enum<E>> E enun(JsonNode n, String k, Class<E> c) {
        return n.hasNonNull(k) ? Enum.valueOf(c, n.get(k).asText()) : null;
    }
}
