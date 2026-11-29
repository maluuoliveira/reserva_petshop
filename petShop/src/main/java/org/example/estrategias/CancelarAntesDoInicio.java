package org.example.estrategias;
import org.example.entities.Agendamento;
import org.example.enuns.StatusAgendamento;
import org.example.interfaces.PoliticaCancelamento;
public class CancelarAntesDoInicio implements PoliticaCancelamento {
    public boolean permiteCancelar(Agendamento a) { return a.getStatus() == StatusAgendamento.MARCADO; }
    public String descricao() { return "Permite cancelar enquanto o atendimento não foi iniciado"; }
}
