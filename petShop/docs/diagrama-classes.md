# Diagrama de classes (modelo atual)

```mermaid
classDiagram
    class Tutor
    class Pet
    class Profissional
    class Veterinario
    class Servico
    class Recinto
    class Agendamento
    class Periodo {
      <<record>>
      LocalDateTime inicio
      LocalDateTime fim
      sobrepoe(Periodo) boolean
    }
    class PoliticaCancelamento {
      <<interface>>
      permiteCancelar(Agendamento) boolean
    }
    class CancelarAntesDoInicio
    class CancelarComAntecedencia
    class Repositorio~T,ID~ {
      <<interface>>
    }
    class JsonRepository~T~ {
      <<abstract>>
    }
    class AgendamentoRepository

    Profissional <|-- Veterinario
    Tutor "1" o-- "0..*" Pet
    Agendamento --> Pet
    Agendamento --> Profissional
    Agendamento --> Servico
    Agendamento --> Recinto
    Agendamento *-- Periodo
    PoliticaCancelamento <|.. CancelarAntesDoInicio
    PoliticaCancelamento <|.. CancelarComAntecedencia
    Repositorio <|.. JsonRepository
    JsonRepository <|-- AgendamentoRepository
```
