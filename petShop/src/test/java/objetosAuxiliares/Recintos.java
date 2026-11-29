package objetosAuxiliares;

import org.example.entities.Recinto;
import org.example.enuns.TipoRecinto;
import org.example.enuns.StatusRecinto;

public class Recintos {

    public static Recinto recintoCirurgia = new Recinto(
            TipoRecinto.CIRURGIA,
            StatusRecinto.DISPONIVEL
    );
}
