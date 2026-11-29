package org.example.interfaces;
import org.example.entities.Servico;
import org.example.auxiliares.Periodo;
import java.math.BigDecimal;
public interface CalculadoraPreco {
    BigDecimal calcular(Servico servico, Periodo periodo);
    String descricao();
}
