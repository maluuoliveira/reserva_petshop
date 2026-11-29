package org.example.estrategias;
import org.example.entities.Servico;
import org.example.auxiliares.Periodo;
import org.example.interfaces.CalculadoraPreco;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class PrecoPorHora implements CalculadoraPreco {
    public BigDecimal calcular(Servico servico, Periodo periodo) {
        long segundos = java.time.Duration.between(periodo.inicio(), periodo.fim()).getSeconds();
        return servico.getValor().multiply(BigDecimal.valueOf(segundos)).divide(BigDecimal.valueOf(3600), 2, RoundingMode.HALF_UP);
    }
    public String descricao() { return "Preço proporcional à duração em horas"; }
}
