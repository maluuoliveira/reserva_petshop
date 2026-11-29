package org.example.entities;

import org.example.enuns.*;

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
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private StatusAgendamento status;

    public Agendamento(Servico servico, Recinto recinto, Profissional profissional, Pet pet) {
        exige(servico, "Serviço"); exige(recinto, "Recinto"); exige(profissional, "Profissional"); exige(pet, "Pet");
        validaAgendamento(servico, profissional, recinto);
        this.servico = servico;
        this.recinto = recinto;
        this.profissional = profissional;
        this.pet = pet;
    }

    public static Agendamento restaurar(String id, Servico servico, Recinto recinto,
                                        Profissional profissional, Pet pet,
                                        LocalDateTime inicio, LocalDateTime fim,
                                        StatusAgendamento status) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID do agendamento é obrigatório");
        if (inicio != null && fim != null && fim.isBefore(inicio)) {
            throw new IllegalArgumentException("O fim do agendamento não pode ser anterior ao início");
        }
        Agendamento agendamento = new Agendamento(servico, recinto, profissional, pet);
        agendamento.id = id;
        agendamento.inicio = inicio;
        agendamento.fim = fim;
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
        return fim;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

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

    public void confirmarAgendamento(Agendamento agendamento) {
        exige(agendamento, "Agendamento");
        validaAgendamento(agendamento.getServico(), agendamento.getProfissional(), agendamento.getRecinto());
        validaRecintoDisponivel(agendamento);
        this.status = StatusAgendamento.MARCADO;
        this.inicio = LocalDateTime.now();
        if (agendamento.getPet().getTemperamento() == TemperamentoPetEnum.REATIVO)
            agendamento.getRecinto().setStatus(StatusRecinto.OCUPADO);
    }

    public void finalizarAgendamento() {
        if (status != StatusAgendamento.MARCADO)
            throw new IllegalStateException("Somente agendamentos marcados podem ser finalizados");
        this.fim = LocalDateTime.now();
        this.status = StatusAgendamento.FINALIZADO;
        if (pet.getTemperamento() == TemperamentoPetEnum.REATIVO
                && recinto.getStatus() == StatusRecinto.OCUPADO) {
            recinto.setStatus(StatusRecinto.DISPONIVEL);
        }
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
