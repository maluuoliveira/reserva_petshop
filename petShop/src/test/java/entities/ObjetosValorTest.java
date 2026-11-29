package entities;

import org.example.auxiliares.Cpf;
import org.example.auxiliares.Email;
import org.example.entities.Recinto;
import org.example.enuns.StatusRecinto;
import org.example.enuns.TipoRecinto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObjetosValorTest {
    @Test
    void cpfAceitaDigitosVerificadoresValidosERejeitaInvalidos() {
        assertEquals("52998224725", new Cpf("529.982.247-25").valor());
        assertThrows(IllegalArgumentException.class, () -> new Cpf("52998224724"));
        assertThrows(IllegalArgumentException.class, () -> new Cpf(null));
    }

    @Test
    void emailAceitaDominiosQueNaoTerminammEmCom() {
        assertEquals("ana@example.org", new Email("ana@example.org").email());
        assertThrows(IllegalArgumentException.class, () -> new Email("ana@localhost"));
    }

    @Test
    void recintoNovoComecaDisponivelEInterdicaoPodeSerDefinida() {
        Recinto recinto = new Recinto(TipoRecinto.CONSULTORIO);
        assertEquals(StatusRecinto.DISPONIVEL, recinto.getStatus());
        recinto.setStatus(StatusRecinto.INTERDITADO);
        assertEquals(StatusRecinto.INTERDITADO, recinto.getStatus());
    }
}
