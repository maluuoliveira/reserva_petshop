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
import java.time.LocalDateTime;
import org.example.auxiliares.Periodo;
import org.example.estrategias.CancelarAntesDoInicio;
import org.example.estrategias.CancelarComAntecedencia;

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
                outroAnimal, periodo()
        );
        agendamentoCirurgia.confirmarAgendamento();
    }

    @Test
    void confirmarAgendamentoCirurgiaComVetrinarioNaoCirurgiao (){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new Agendamento(
                servicoCirurgia,
                recintoCirurgia,
                clinicoGeral,
                outroAnimal, periodo()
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
                recinto, profissionalCirurgia, petReativo, periodo());

        agendamento.confirmarAgendamento();
        assertEquals(StatusRecinto.OCUPADO, recinto.getStatus());
        assertThrows(IllegalStateException.class, () -> new Agendamento(
                new Servico("Consulta", "30 min", TipoServico.CONSULTA, new java.math.BigDecimal("50")),
                recinto, profissionalCirurgia, outroAnimal, periodo()).confirmarAgendamento(
                new Agendamento(new Servico("Consulta", "30 min", TipoServico.CONSULTA, new java.math.BigDecimal("50")),
                        recinto, profissionalCirurgia, outroAnimal, periodo())));

        agendamento.iniciar();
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
                recinto, profissionalCirurgia, outroAnimal, periodo());
        agendamento.confirmarAgendamento();
        assertEquals(StatusRecinto.DISPONIVEL, recinto.getStatus());
    }

    private static Periodo periodo() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(2);
        return new Periodo(inicio, inicio.plusHours(1));
    }

    @Test
    void transicoesEPoliticasDeCancelamentoSaoAplicadas() {
        LocalDateTime inicioCurto = LocalDateTime.now().plusHours(12);
        Agendamento a = new Agendamento(new Servico("Consulta", "30 min", TipoServico.CONSULTA,
                new java.math.BigDecimal("50")), new Recinto(TipoRecinto.CONSULTORIO),
                profissionalCirurgia, outroAnimal, new Periodo(inicioCurto, inicioCurto.plusHours(1)));
        a.confirmarAgendamento();
        assertThrows(IllegalStateException.class, a::finalizarAgendamento);
        assertFalse(new CancelarComAntecedencia().permiteCancelar(a));
        assertTrue(new CancelarAntesDoInicio().permiteCancelar(a));
        a.cancelar(new CancelarAntesDoInicio());
        assertEquals(StatusAgendamento.CANCELADO, a.getStatus());
        assertThrows(IllegalStateException.class, a::iniciar);
    }

    @Test
    void politicaDeAntecedenciaPermiteCancelamentoComMaisDe24Horas() {
        LocalDateTime inicio = LocalDateTime.now().plusDays(2);
        Agendamento a = new Agendamento(new Servico("Consulta", "30 min", TipoServico.CONSULTA,
                new java.math.BigDecimal("50")), new Recinto(TipoRecinto.CONSULTORIO),
                profissionalCirurgia, outroAnimal, new Periodo(inicio, inicio.plusHours(1)));
        a.confirmarAgendamento();
        a.cancelar(new CancelarComAntecedencia());
        assertEquals(StatusAgendamento.CANCELADO, a.getStatus());
    }
}
