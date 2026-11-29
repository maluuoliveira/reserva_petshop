package objetosAuxiliares;

import org.example.entities.Servico;
import org.example.enuns.TipoServico;

public class Servicos {

    public static Servico servicoCirurgia = new Servico(
            "Cirurgia",
            "1 hora",
            TipoServico.CIRURGIA,
            new java.math.BigDecimal("150.00")
    );
}
