package org.example.repositories;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.entities.*;
import org.example.enuns.StatusAgendamento;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.math.BigDecimal;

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
        n.put("fim", a.getPeriodo() == null ? null : a.getPeriodo().fim().toString());
        n.put("fimRealizado", a.getFim() == null ? null : a.getFim().toString());
        n.put("status", a.getStatus() == null ? null : a.getStatus().name());
        return n;
    }

    @Override
    protected Agendamento deJson(JsonNode n) {
        Pet pet = buscar(pets, txt(n, "petId"), "pet");
        Profissional profissional = buscar(profissionais, txt(n, "profissionalId"), "profissional");
        Recinto recinto = buscar(recintos, txt(n, "recintoId"), "recinto");
        Servico servico = buscar(servicos, txt(n, "servicoId"), "serviço");
        StatusAgendamento status = status(n);
        LocalDateTime fimRealizado = dataHora(n, "fimRealizado");
        if (fimRealizado == null && status == StatusAgendamento.FINALIZADO)
            fimRealizado = dataHora(n, "fim"); // compatibilidade com JSON anterior ao campo fimRealizado
        return Agendamento.restaurar(
                txt(n, "id"), servico, recinto, profissional, pet,
                dataHora(n, "inicio"), dataHora(n, "fim"), fimRealizado, status
        );
    }

    public synchronized Agendamento salvarValidandoConflitos(Agendamento novo) {
        boolean conflita = listar().stream()
                .filter(a -> a.getRecinto().getId().equals(novo.getRecinto().getId()))
                .filter(a -> a.getStatus() == StatusAgendamento.MARCADO || a.getStatus() == StatusAgendamento.INICIADO)
                .anyMatch(a -> a.getPeriodo().sobrepoe(novo.getPeriodo()));
        if (conflita) throw new IllegalStateException("Já existe um agendamento ativo sobreposto para esse recinto");
        return salvar(novo);
    }

    public List<Agendamento> buscarPorStatus(StatusAgendamento status) {
        return listar().stream().filter(a -> a.getStatus() == status).toList();
    }

    public List<Agendamento> buscarPorProfissional(String profissionalId) {
        return listar().stream().filter(a -> a.getProfissional().getId().equals(profissionalId))
                .sorted(Comparator.comparing(a -> a.getPeriodo().inicio())).toList();
    }

    public List<Agendamento> buscarPorRecinto(String recintoId) {
        return listar().stream().filter(a -> a.getRecinto().getId().equals(recintoId))
                .sorted(Comparator.comparing(a -> a.getPeriodo().inicio())).toList();
    }

    public List<Agendamento> buscarPorPeriodo(LocalDateTime de, LocalDateTime ate) {
        if (de == null || ate == null || !de.isBefore(ate)) throw new IllegalArgumentException("Período de consulta inválido");
        return listar().stream().filter(a -> a.getPeriodo().inicio().isBefore(ate) && a.getPeriodo().fim().isAfter(de))
                .sorted(Comparator.comparing(a -> a.getPeriodo().inicio())).toList();
    }

    public String gerarRelatorio() {
        List<Agendamento> todos = listar();
        var porStatus = todos.stream().collect(Collectors.groupingBy(Agendamento::getStatus, Collectors.counting()));
        BigDecimal total = todos.stream().filter(a -> a.getStatus() != StatusAgendamento.CANCELADO)
                .map(a -> a.getServico().getValor()).reduce(BigDecimal.ZERO, BigDecimal::add);
        return "Relatório de agendamentos\nTotal: " + todos.size() + "\nPor status: " + porStatus + "\nValor base dos serviços: R$ " + total;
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
