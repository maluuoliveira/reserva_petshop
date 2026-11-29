package entities;

import org.example.auxiliares.Periodo;
import org.example.entities.Servico;
import org.example.enuns.TipoServico;
import org.example.estrategias.PrecoFixo;
import org.example.estrategias.PrecoPorHora;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraPrecoTest {
    @Test void calculaPrecoFixoEProporcionalAoTempo() {
        Servico s = new Servico("Atendimento", "30 min", TipoServico.CONSULTA, new BigDecimal("120.00"));
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 1, 10, 0);
        Periodo periodo = new Periodo(inicio, inicio.plusMinutes(90));
        assertEquals(new BigDecimal("120.00"), new PrecoFixo().calcular(s, periodo));
        assertEquals(new BigDecimal("180.00"), new PrecoPorHora().calcular(s, periodo));
    }
}
