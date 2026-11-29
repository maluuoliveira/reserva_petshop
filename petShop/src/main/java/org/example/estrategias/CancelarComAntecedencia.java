package org.example.estrategias;
import org.example.entities.Agendamento;
import org.example.enuns.StatusAgendamento;
import org.example.interfaces.PoliticaCancelamento;
import java.time.Duration;
import java.time.LocalDateTime;
public class CancelarComAntecedencia implements PoliticaCancelamento {
    public boolean permiteCancelar(Agendamento a) {
        return a.getStatus() == StatusAgendamento.MARCADO && Duration.between(LocalDateTime.now(), a.getPeriodo().inicio()).toHours() >= 24;
    }
    public String descricao() { return "Permite cancelar até 24 horas antes do início"; }
}
