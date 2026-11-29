package entities;

import objetosAuxiliares.Pets;
import objetosAuxiliares.Profissionais;
import objetosAuxiliares.Recintos;
import objetosAuxiliares.Servicos;
import org.example.entities.*;
import org.example.enuns.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import org.example.auxiliares.Cpf;
import org.example.auxiliares.Email;
import org.example.enuns.StatusRecinto;
import java.util.List;

public class AgendamentoTest {

    Servico servicoCirurgia = Servicos.servicoCirurgia;
    Recinto recintoCirurgia = Recintos.recintoCirurgia;
    Pet outroAnimal = Pets.outroAnimal;
    Profissional profissionalCirurgia = Profissionais.cirurgiao;
    Profissional clinicoGeral = Profissionais.clinicoGeral;

    @Test
    void confirmarAgendamentoCirurgia (){
        Agendamento agendamentoCirurgia = new Agendamento(
                servicoCirurgia,
                recintoCirurgia,
                profissionalCirurgia,
                outroAnimal
        );
        agendamentoCirurgia.confirmarAgendamento(agendamentoCirurgia);
    }

    @Test
    void confirmarAgendamentoCirurgiaComVetrinarioNaoCirurgiao (){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new Agendamento(
                servicoCirurgia,
                recintoCirurgia,
                clinicoGeral,
                outroAnimal
        ));

        assertEquals("O veterinário selecionado não é um cirurgião", exception.getMessage());
    }

    @Test
    void petReativoOcupaRecintoEFinalizarLibera() {
        Tutor tutor = new Tutor("Ana", new Cpf("12345678909"), new Email("ana@example.com"), "11999999999", List.of());
        Pet petReativo = new Pet("Rex", 3, TemperamentoPetEnum.REATIVO, PortePetEnum.M,
                Especie.CACHORRO, null, tutor);
        Recinto recinto = new Recinto(TipoRecinto.CONSULTORIO);
        Agendamento agendamento = new Agendamento(
                new Servico("Consulta", "30 min", TipoServico.CONSULTA, new java.math.BigDecimal("50")),
                recinto, profissionalCirurgia, petReativo);

        agendamento.confirmarAgendamento(agendamento);
        assertEquals(StatusRecinto.OCUPADO, recinto.getStatus());
        assertThrows(IllegalStateException.class, () -> new Agendamento(
                new Servico("Consulta", "30 min", TipoServico.CONSULTA, new java.math.BigDecimal("50")),
                recinto, profissionalCirurgia, outroAnimal).confirmarAgendamento(
                new Agendamento(new Servico("Consulta", "30 min", TipoServico.CONSULTA, new java.math.BigDecimal("50")),
                        recinto, profissionalCirurgia, outroAnimal)));

        agendamento.finalizarAgendamento();
        assertEquals(StatusAgendamento.FINALIZADO, agendamento.getStatus());
        assertNotNull(agendamento.getFim());
        assertEquals(StatusRecinto.DISPONIVEL, recinto.getStatus());
    }

    @Test
    void petNaoReativoNaoOcupaRecinto() {
        Recinto recinto = new Recinto(TipoRecinto.CONSULTORIO);
        Agendamento agendamento = new Agendamento(
                new Servico("Consulta", "30 min", TipoServico.CONSULTA, new java.math.BigDecimal("50")),
                recinto, profissionalCirurgia, outroAnimal);
        agendamento.confirmarAgendamento(agendamento);
        assertEquals(StatusRecinto.DISPONIVEL, recinto.getStatus());
    }
}
