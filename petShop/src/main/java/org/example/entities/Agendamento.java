package org.example.entities;

import org.example.enuns.*;
import org.example.auxiliares.Periodo;
import org.example.interfaces.PoliticaCancelamento;

import java.time.LocalDateTime;
import java.util.UUID;

public class Agendamento {
    private String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID é obrigatório");
        this.id = id;
    }

    private Pet pet;
    private Profissional profissional;
    private Recinto recinto;
    private Servico servico;
    private Periodo periodo;
    private LocalDateTime fimRealizado;
    private StatusAgendamento status;

    public Agendamento(Servico servico, Recinto recinto, Profissional profissional, Pet pet, Periodo periodo) {
        exige(servico, "Serviço"); exige(recinto, "Recinto"); exige(profissional, "Profissional"); exige(pet, "Pet");
        validaAgendamento(servico, profissional, recinto);
        this.servico = servico;
        this.recinto = recinto;
        this.profissional = profissional;
        this.pet = pet;
        this.periodo = exige(periodo, "Período");
    }

    public static Agendamento restaurar(String id, Servico servico, Recinto recinto,
                                        Profissional profissional, Pet pet,
                                        LocalDateTime inicio, LocalDateTime fim,
                                        StatusAgendamento status) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID do agendamento é obrigatório");
        return restaurar(id, servico, recinto, profissional, pet, inicio, fim,
                status == StatusAgendamento.FINALIZADO ? fim : null, status);
    }

    public static Agendamento restaurar(String id, Servico servico, Recinto recinto,
                                        Profissional profissional, Pet pet,
                                        LocalDateTime inicio, LocalDateTime fimPrevisto,
                                        LocalDateTime fimRealizado, StatusAgendamento status) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID do agendamento é obrigatório");
        exige(status, "Status");
        if ((status == StatusAgendamento.MARCADO || status == StatusAgendamento.INICIADO) && fimRealizado != null)
            throw new IllegalArgumentException("Agendamento ativo não pode ter horário de finalização");
        if (status == StatusAgendamento.FINALIZADO && fimRealizado == null)
            throw new IllegalArgumentException("Agendamento finalizado exige horário de finalização");
        Agendamento agendamento = new Agendamento(servico, recinto, profissional, pet, new Periodo(inicio, fimPrevisto));
        agendamento.id = id;
        agendamento.fimRealizado = fimRealizado;
        agendamento.status = status;
        return agendamento;
    }

    public Pet getPet() {
        return pet;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public Recinto getRecinto() {
        return recinto;
    }

    public Servico getServico() {
        return servico;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public LocalDateTime getFim() {
        return fimRealizado;
    }

    public LocalDateTime getInicio() {
        return periodo == null ? null : periodo.inicio();
    }
    public Periodo getPeriodo() { return periodo; }

    public void setPet(Pet pet) {
        this.pet = exige(pet, "Pet");
    }

    public void setProfissionais(Profissional profissional) {
        this.profissional = exige(profissional, "Profissional");
    }

    public void setRecinto(Recinto recinto) {
        this.recinto = exige(recinto, "Recinto");
    }

    public void setServicos(Servico servico) {
        this.servico = exige(servico, "Serviço");
    }

    public void confirmarAgendamento() {
        if (status != null) throw new IllegalStateException("Agendamento já confirmado ou encerrado");
        validaAgendamento(servico, profissional, recinto);
        validaRecintoDisponivel(this);
        this.status = StatusAgendamento.MARCADO;
        if (pet.getTemperamento() == TemperamentoPetEnum.REATIVO) recinto.setStatus(StatusRecinto.OCUPADO);
    }

    /** Compatibilidade com chamadas antigas; a instância confirmada é sempre esta. */
    public void confirmarAgendamento(Agendamento ignorado) { confirmarAgendamento(); }

    public void iniciar() {
        if (status != StatusAgendamento.MARCADO) throw new IllegalStateException("Somente agendamento marcado pode ser iniciado");
        status = StatusAgendamento.INICIADO;
    }

    public void finalizarAgendamento() {
        if (status != StatusAgendamento.INICIADO)
            throw new IllegalStateException("Somente agendamentos iniciados podem ser finalizados");
        this.fimRealizado = LocalDateTime.now();
        this.status = StatusAgendamento.FINALIZADO;
        liberarRecintoReativo();
    }

    public void cancelar(PoliticaCancelamento politica) {
        exige(politica, "Política de cancelamento");
        if (!politica.permiteCancelar(this)) throw new IllegalStateException("A política não permite cancelar este agendamento");
        status = StatusAgendamento.CANCELADO;
        liberarRecintoReativo();
    }

    private void liberarRecintoReativo() {
        if (pet.getTemperamento() == TemperamentoPetEnum.REATIVO && recinto.getStatus() == StatusRecinto.OCUPADO)
            recinto.setStatus(StatusRecinto.DISPONIVEL);
    }

    public void validaAgendamento(Servico servico, Profissional profissional, Recinto recinto) {
        exige(servico, "Serviço"); exige(profissional, "Profissional"); exige(recinto, "Recinto");
        exige(servico.getTipo(), "Tipo do serviço");
        switch (servico.getTipo()) {
            case CIRURGIA -> validaServicoDeCirurgia(servico, profissional, recinto);
        }
    }

    public void validaRecintoDisponivel(Agendamento agendamento) {
        if (agendamento.getRecinto().getStatus() != StatusRecinto.DISPONIVEL)
            throw new IllegalStateException("O recinto não está disponível para agendamento");
    }

    public void validaServicoDeCirurgia(Servico servico, Profissional profissional, Recinto recinto) {

        if (servico.getTipo().equals(TipoServico.CIRURGIA)) {

            if (profissional.getFormacao() != Formacao.MEDICINA_VETERINARIA)
                throw new IllegalArgumentException("O profissional selecionado não é um veterinário");

            if (profissional instanceof Veterinario veterinario) {

                if (veterinario.getEspecializacao() != Especializacao.CIRURGIAO)
                    throw new IllegalArgumentException("O veterinário selecionado não é um cirurgião");

            }

        }

    }

    private static <T> T exige(T valor, String campo) {
        if (valor == null) throw new IllegalArgumentException(campo + " é obrigatório");
        return valor;
    }
}
