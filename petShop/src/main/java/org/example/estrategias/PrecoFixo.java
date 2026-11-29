package org.example.estrategias;
import org.example.entities.Servico;
import org.example.auxiliares.Periodo;
import org.example.interfaces.CalculadoraPreco;
import java.math.BigDecimal;
public class PrecoFixo implements CalculadoraPreco {
    public BigDecimal calcular(Servico servico, Periodo periodo) { return servico.getValor(); }
    public String descricao() { return "Preço fixo por serviço"; }
}
