# Decisões de projeto

## Variante e regra própria

Adotamos a variante **Serviços e atendimentos** aplicada a um pet shop. O recurso
disputado é o recinto. Como regra do domínio, agendamentos de pets com temperamento
`REATIVO` ocupam o recinto até conclusão ou cancelamento; todos os agendamentos,
independentemente do temperamento, passam pela verificação de conflitos de período.

## Período

`Periodo` é um record imutável contendo início e fim. O início precisa ser anterior
ao fim. Os intervalos são semiabertos `[início, fim)`, então dois atendimentos que
terminam e começam no mesmo instante são compatíveis.

## Persistência

Repositories JSON mantêm a persistência explícita e inspecionável com Jackson.
`Repositorio<T, ID>` define operações comuns, enquanto cada repository converte
seu tipo concreto. Agendamentos persistem IDs das relações e os extremos do período.

## Estratégias

`PoliticaCancelamento` permite substituir a regra de cancelamento sem espalhar
condicionais: há uma política que permite cancelar antes do início e outra que
exige 24 horas de antecedência. Os valores monetários dos serviços são mantidos
em `BigDecimal` e representam um preço fixo por serviço.

## Cálculo de preço

O enunciado pede duas formas de cálculo de preço ou custo. A equipe não encontrou
uma segunda forma que corresponda a uma regra real do pet shop: uma tarifa por
hora, por exemplo, não está definida no domínio e seria inventada apenas para
cumprir a quantidade solicitada. Assim, o sistema mantém o preço fixo cadastrado
para cada serviço e não implementa uma segunda estratégia. Este requisito fica
explicitamente pendente de validação com o professor; a decisão evita apresentar
uma regra artificial como regra do negócio.

## Alternativas descartadas

- Banco de dados ou ORM: descartados para manter a persistência didática e em
  formato aberto, como permite o enunciado.
- `double` para dinheiro: descartado por imprecisão decimal.
- Reservas sem período: descartadas porque não permitiriam detectar conflitos.
- Condicionais de cada regra de cancelamento na entidade: substituídas por
  estratégias injetadas no momento da operação.
- Segunda regra de cálculo monetário sem fundamento no domínio: não adicionada;
  requer validação com o professor conforme descrito acima.
