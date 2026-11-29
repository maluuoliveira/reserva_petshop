package org.example.interfaces;
import org.example.entities.Agendamento;
public interface PoliticaCancelamento {
    boolean permiteCancelar(Agendamento agendamento);
    String descricao();
}
