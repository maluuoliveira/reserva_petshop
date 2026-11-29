package entities;

import org.example.auxiliares.Periodo;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class PeriodoTest {
    @Test void periodoExigeInicioAnteriorAoFim() {
        LocalDateTime agora = LocalDateTime.now();
        assertThrows(IllegalArgumentException.class, () -> new Periodo(agora, agora));
        assertThrows(IllegalArgumentException.class, () -> new Periodo(agora.plusHours(1), agora));
    }
    @Test void detectaSobreposicaoMasAceitaPeriodosAdjacentes() {
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 1, 10, 0);
        Periodo primeiro = new Periodo(inicio, inicio.plusHours(1));
        assertTrue(primeiro.sobrepoe(new Periodo(inicio.plusMinutes(30), inicio.plusHours(2))));
        assertFalse(primeiro.sobrepoe(new Periodo(inicio.plusHours(1), inicio.plusHours(2))));
    }
}
