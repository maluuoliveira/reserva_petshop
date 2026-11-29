package org.example.auxiliares;
import java.time.Duration;
import java.time.LocalDateTime;
public record Periodo(LocalDateTime inicio, LocalDateTime fim) {
    public Periodo {
        if (inicio == null || fim == null) throw new IllegalArgumentException("Início e fim do período são obrigatórios");
        if (!inicio.isBefore(fim)) throw new IllegalArgumentException("O início deve ser anterior ao fim");
    }
    public boolean sobrepoe(Periodo outro) { return inicio.isBefore(outro.fim) && outro.inicio.isBefore(fim); }
    public long minutos() { return Duration.between(inicio, fim).toMinutes(); }
}
