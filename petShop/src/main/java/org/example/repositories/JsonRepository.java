package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.interfaces.Repositorio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Operações comuns de arquivo para os repositórios JSON do projeto.
 */
public abstract class JsonRepository<T> implements Repositorio<T, String> {
    protected final ObjectMapper mapper = new ObjectMapper().findAndRegisterModules();
    private final Path arquivo;

    protected JsonRepository(Path arquivo) {
        this.arquivo = arquivo;
    }

    protected abstract String idDe(T entidade);

    protected abstract ObjectNode paraJson(T entidade);

    protected abstract T deJson(JsonNode json);

    public synchronized T salvar(T entidade) {
        if (entidade == null) throw new IllegalArgumentException("Entidade não pode ser nula");
        List<T> entidades = listar();
        String id = idDe(entidade);
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID da entidade é obrigatório");
        if (entidades.stream().anyMatch(item -> id != null && id.equals(idDe(item)))) {
            throw new IllegalArgumentException("Já existe registro com o ID " + id);
        }
        entidades.add(entidade);
        gravar(entidades);
        return entidade;
    }

    public synchronized T atualizar(T entidade) {
        if (entidade == null) throw new IllegalArgumentException("Entidade não pode ser nula");
        List<T> entidades = listar();
        String id = idDe(entidade);
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID da entidade é obrigatório");
        int indice = -1;
        for (int i = 0; i < entidades.size(); i++) {
            if (id.equals(idDe(entidades.get(i)))) {
                indice = i;
                break;
            }
        }
        if (indice < 0) throw new IllegalArgumentException("Registro não encontrado: " + id);
        entidades.set(indice, entidade);
        gravar(entidades);
        return entidade;
    }

    public synchronized Optional<T> buscarPorId(String id) {
        if (id == null || id.isBlank()) return Optional.empty();
        return listar().stream().filter(item -> id.equals(idDe(item))).findFirst();
    }

    public synchronized List<T> listar() {
        if (!Files.exists(arquivo)) return new ArrayList<>();
        try {
            JsonNode raiz = mapper.readTree(arquivo.toFile());
            if (raiz == null || !raiz.isArray()) throw new IOException("A raiz do JSON deve ser uma lista");
            List<T> resultado = new ArrayList<>();
            for (JsonNode item : raiz) resultado.add(deJson(item));
            return resultado;
        } catch (IOException | RuntimeException e) {
            throw new IllegalStateException("Não foi possível ler " + arquivo + ": " + e.getMessage(), e);
        }
    }

    public synchronized boolean excluir(String id) {
        if (id == null || id.isBlank()) return false;
        List<T> entidades = listar();
        boolean removido = entidades.removeIf(item -> id.equals(idDe(item)));
        if (removido) gravar(entidades);
        return removido;
    }

    protected Path arquivo() {
        return arquivo;
    }

    private void gravar(List<T> entidades) {
        try {
            Path absoluto = arquivo.toAbsolutePath();
            Files.createDirectories(absoluto.getParent());
            ArrayNode raiz = mapper.createArrayNode();
            for (T entidade : entidades) raiz.add(paraJson(entidade));
            Path temporario = Files.createTempFile(absoluto.getParent(), absoluto.getFileName().toString(), ".tmp");
            try {
                mapper.writerWithDefaultPrettyPrinter().writeValue(temporario.toFile(), raiz);
                try {
                    Files.move(temporario, absoluto, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (IOException semAtomicidade) {
                    Files.move(temporario, absoluto, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temporario);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível salvar " + arquivo + ": " + e.getMessage(), e);
        }
    }
}
