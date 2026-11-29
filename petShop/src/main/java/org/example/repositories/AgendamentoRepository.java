package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.entities.*;
import org.example.enuns.StatusAgendamento;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class AgendamentoRepository extends JsonRepository<Agendamento> {
    private final PetRepository pets;
    private final ProfissionalRepository profissionais;
    private final RecintoRepository recintos;
    private final ServicoRepository servicos;

    public AgendamentoRepository() {
        this(Path.of("data", "agendamentos.json"),
                new PetRepository(),
                new ProfissionalRepository(),
                new RecintoRepository(),
                new ServicoRepository()
        );
    }

    public AgendamentoRepository(
            Path arquivo,
            PetRepository pets,
            ProfissionalRepository profissionais,
            RecintoRepository recintos,
            ServicoRepository servicos
    ) {
        super(arquivo);
        this.pets = pets;
        this.profissionais = profissionais;
        this.recintos = recintos;
        this.servicos = servicos;
    }

    @Override
    protected String idDe(Agendamento a) {
        return a.getId();
    }

    @Override
    protected ObjectNode paraJson(Agendamento a) {
        ObjectNode n = mapper.createObjectNode();
        n.put("id", a.getId());
        n.put("petId", a.getPet() == null ? null : a.getPet().getId());
        n.put("profissionalId", a.getProfissional() == null ? null : a.getProfissional().getId());
        n.put("recintoId", a.getRecinto() == null ? null : a.getRecinto().getId());
        n.put("servicoId", a.getServico() == null ? null : a.getServico().getId());
        n.put("inicio", a.getInicio() == null ? null : a.getInicio().toString());
        n.put("fim", a.getFim() == null ? null : a.getFim().toString());
        n.put("status", a.getStatus() == null ? null : a.getStatus().name());
        return n;
    }

    @Override
    protected Agendamento deJson(JsonNode n) {
        Pet pet = buscar(pets, txt(n, "petId"), "pet");
        Profissional profissional = buscar(profissionais, txt(n, "profissionalId"), "profissional");
        Recinto recinto = buscar(recintos, txt(n, "recintoId"), "recinto");
        Servico servico = buscar(servicos, txt(n, "servicoId"), "serviço");
        return Agendamento.restaurar(
                txt(n, "id"), servico, recinto, profissional, pet,
                dataHora(n, "inicio"), dataHora(n, "fim"), status(n)
        );
    }

    public List<Agendamento> buscarPorStatus(StatusAgendamento status) {
        return listar().stream().filter(a -> a.getStatus() == status).toList();
    }

    private static <T> T buscar(JsonRepository<T> repo, String id, String tipo) {
        if (id == null) throw new IllegalStateException("Agendamento sem ID de " + tipo);
        return repo.buscarPorId(id).orElseThrow(() -> new IllegalStateException(tipo + " não encontrado: " + id));
    }

    private static String txt(JsonNode n, String k) {
        return n.hasNonNull(k) ? n.get(k).asText() : null;
    }

    private static LocalDateTime dataHora(JsonNode n, String campo) {
        String valor = txt(n, campo);
        return valor == null ? null : LocalDateTime.parse(valor);
    }

    private static StatusAgendamento status(JsonNode n) {
        String valor = txt(n, "status");
        return valor == null ? null : StatusAgendamento.valueOf(valor);
    }
}
