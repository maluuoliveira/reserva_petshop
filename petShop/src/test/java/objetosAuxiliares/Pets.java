package objetosAuxiliares;

import org.example.entities.Pet;
import org.example.enuns.Especie;
import org.example.enuns.PortePetEnum;
import org.example.enuns.TemperamentoPetEnum;

public class Pets {
    private static final org.example.entities.Tutor TUTOR = new org.example.entities.Tutor(
            "Tutor teste", new org.example.auxiliares.Cpf("12345678909"),
            new org.example.auxiliares.Email("tutor@example.com"), "11999999999", java.util.List.of());

    public static Pet outroAnimal = new Pet(
                "Macaco",
                2,
                TemperamentoPetEnum.CALMO,
                PortePetEnum.M,
                Especie.OUTRO,
                "MACACO NARIGUDO",
                TUTOR
    );

    public static Pet cachorroBravo = new Pet(
                "Bob",
                2,
                TemperamentoPetEnum.REATIVO,
                PortePetEnum.G,
                Especie.CACHORRO,
                null,
                TUTOR
    );
}
