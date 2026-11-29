package repositories;

import org.example.auxiliares.Cpf;
import org.example.auxiliares.Email;
import org.example.entities.*;
import org.example.enuns.*;
import org.example.repositories.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;
import org.example.auxiliares.Periodo;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AgendamentoRepositoryTest {
    @TempDir Path pasta;

    @Test
    void salvaERecuperaAgendamentoComRelacionamentos() {
        Path tutorFile=pasta.resolve("tutores.json"), petFile=pasta.resolve("pets.json");
        Path profFile=pasta.resolve("profissionais.json"), recintoFile=pasta.resolve("recintos.json");
        Path servicoFile=pasta.resolve("servicos.json"), agendaFile=pasta.resolve("agendamentos.json");
        TutorRepository tutores=new TutorRepository(tutorFile);
        PetRepository pets=new PetRepository(petFile,tutores);
        ProfissionalRepository profissionais=new ProfissionalRepository(profFile);
        RecintoRepository recintos=new RecintoRepository(recintoFile);
        ServicoRepository servicos=new ServicoRepository(servicoFile);
        Tutor tutor=new Tutor("Ana",new Cpf("12345678909"),new Email("ana@example.com"),"11999999999", List.of());
        Pet pet=new Pet("Rex",3,TemperamentoPetEnum.CALMO,PortePetEnum.M,Especie.CACHORRO,null,tutor);
        Profissional profissional=new Veterinario("Dra",TipoProfissional.VETERINARIO,"11988888888",new BigDecimal("3000"),30,
                new Cpf("52998224725"),Formacao.MEDICINA_VETERINARIA,"CRMV-1",Especializacao.CIRURGIAO);
        Recinto recinto=new Recinto(TipoRecinto.CIRURGIA,StatusRecinto.DISPONIVEL);
        Servico servico=new Servico("Cirurgia","1h",TipoServico.CIRURGIA,new BigDecimal("150.00"));
        tutores.salvar(tutor); pets.salvar(pet); profissionais.salvar(profissional); recintos.salvar(recinto); servicos.salvar(servico);
        LocalDateTime inicio = LocalDateTime.now().plusDays(2);
        Agendamento agendamento=new Agendamento(servico,recinto,profissional,pet,new Periodo(inicio,inicio.plusHours(1)));
        agendamento.confirmarAgendamento();
        AgendamentoRepository agendas = new AgendamentoRepository(agendaFile,pets,profissionais,recintos,servicos);
        agendas.salvarValidandoConflitos(agendamento);
        Agendamento sobreposto = new Agendamento(servico, recinto, profissional, pet,
                new Periodo(inicio.plusMinutes(30), inicio.plusHours(2)));
        sobreposto.confirmarAgendamento();
        assertThrows(IllegalStateException.class, () -> agendas.salvarValidandoConflitos(sobreposto));
        Agendamento adjacente = new Agendamento(servico, recinto, profissional, pet,
                new Periodo(inicio.plusHours(1), inicio.plusHours(2)));
        adjacente.confirmarAgendamento();
        agendas.salvarValidandoConflitos(adjacente);
        assertEquals(2, agendas.buscarPorPeriodo(inicio, inicio.plusHours(3)).size());

        // Instâncias novas simulam o encerramento e uma nova execução da aplicação.
        TutorRepository tutoresNovos=new TutorRepository(tutorFile);
        PetRepository petsNovos=new PetRepository(petFile,tutoresNovos);
        ProfissionalRepository profissionaisNovos=new ProfissionalRepository(profFile);
        RecintoRepository recintosNovos=new RecintoRepository(recintoFile);
        ServicoRepository servicosNovos=new ServicoRepository(servicoFile);
        Agendamento restaurado=new AgendamentoRepository(agendaFile,petsNovos,profissionaisNovos,recintosNovos,servicosNovos)
                .buscarPorId(agendamento.getId()).orElseThrow();

        assertEquals(agendamento.getId(),restaurado.getId());
        assertEquals(StatusAgendamento.MARCADO,restaurado.getStatus());
        assertEquals(agendamento.getPeriodo(), restaurado.getPeriodo());
        assertEquals(pet.getId(),restaurado.getPet().getId());
        assertEquals(profissional.getId(),restaurado.getProfissional().getId());
        assertEquals(recinto.getId(),restaurado.getRecinto().getId());
        assertEquals(servico.getId(),restaurado.getServico().getId());
    }
}
