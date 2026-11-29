# Plataforma de Reservas para Pet Shop

Projeto acadêmico em Java para gerenciar profissionais, tutores, pets, serviços,
recintos e agendamentos. O projeto adota a variante **Serviços e atendimentos**.
Os dados são persistidos em arquivos JSON na pasta `data/`.

## Equipe

- Diogo Marcelino Pedroso de Lima
- Maria Luiza de Oliveira Fernandes

## Requisitos

- JDK 25
- Maven Wrapper incluído no projeto

O Maven Wrapper baixa e utiliza a versão do Maven configurada no projeto. O JDK
25 precisa estar instalado.

## Como executar

Abra um terminal na pasta `petShop` e compile o projeto:

```bash
./mvnw clean compile
```

Inicie a aplicação interativa pelo Maven, que inclui as dependências do projeto
no classpath:

```bash
./mvnw exec:java
```

Use o menu numerado para cadastrar profissionais, tutores, pets, serviços e
recintos; criar, iniciar, finalizar ou cancelar agendamentos; consultar e
filtrar reservas; alterar status de recinto; e gerar relatório.
Para sair, selecione `0`.

### Fluxo básico

1. Cadastre um veterinário e um tutor.
2. Cadastre um pet associado ao tutor.
3. Cadastre um serviço e um recinto.
4. Crie um agendamento informando separadamente a data (`dd/MM/aaaa`) e a hora
   (`HH:mm`) do início e do fim.
5. Inicie o atendimento e finalize-o quando terminar, ou cancele-o conforme
   uma das políticas apresentadas.

O cadastro de profissional apresenta as opções do enum, mas atualmente apenas
veterinários têm entidade concreta suportada pela persistência JSON.

## Regras de agendamento e recinto

- Um recinto novo recebe automaticamente o status `DISPONIVEL`.
- Os status possíveis são `DISPONIVEL`, `OCUPADO` e `INTERDITADO`.
- Agendamentos só podem ser confirmados em recintos disponíveis.
- Não são permitidos períodos sobrepostos para o mesmo recinto; períodos
  adjacentes são aceitos.
- Ao agendar um pet com temperamento `REATIVO`, o recinto passa a `OCUPADO` e
  não aceita novos agendamentos.
- Ao finalizar esse agendamento, o recinto volta a `DISPONIVEL`. Pets com outro
  temperamento não alteram o status do recinto.
- A finalização registra o horário de fim e muda o status do agendamento para
  `FINALIZADO`.
- Um agendamento segue as transições `MARCADO -> INICIADO -> FINALIZADO`, ou
  `MARCADO -> CANCELADO`; transições inválidas são rejeitadas.
- O cancelamento pode seguir uma política que permite cancelar antes do início
  ou uma política que exige 24 horas de antecedência.
- Os valores dos serviços são armazenados em `BigDecimal`.

### Preço e custo

O sistema registra um valor fixo para cada serviço. A equipe não identificou uma
segunda forma de cálculo que represente uma regra real do pet shop; adicionar, por
exemplo, uma cobrança por hora seria artificial para o modelo atual. Por isso,
não foi criada uma segunda política de preço. Esse requisito do enunciado fica
registrado como não implementado e deve ser apresentado ao professor para validar
se a justificativa é aceita para a variante escolhida.

## Persistência

Os repositories criam e atualizam arquivos JSON em `data/` conforme as
entidades são cadastradas. Os principais arquivos são:

- `profissionais.json`
- `tutores.json`
- `pets.json`
- `servicos.json`
- `recintos.json`
- `agendamentos.json`

Os agendamentos armazenam referências por ID às entidades relacionadas; por
isso, mantenha os arquivos JSON juntos. O status legado `LIVRE` em arquivos de
recintos é interpretado como `DISPONIVEL`.

## Consultas e relatório

As consultas de agendamentos podem filtrar por profissional, recinto ou período
e são ordenadas pelo início. O relatório apresenta a quantidade de agendamentos,
a distribuição por status e a soma dos valores base dos serviços não cancelados.

## Decisões e modelo

- Decisões arquiteturais: [docs/decisoes.md](docs/decisoes.md).
- Diagrama de classes: [docs/diagrama-classes.md](docs/diagrama-classes.md).
- Registro de uso de IA: [IA_USAGE.md](IA_USAGE.md).

## Testes

Execute a suíte automatizada com:

```bash
./mvnw test
```

No Windows, use `mvnw.cmd` no lugar de `./mvnw`:

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd exec:java
.\mvnw.cmd test
```

## Estrutura

- `src/main/java/org/example/entities`: entidades do domínio.
- `src/main/java/org/example/enuns`: enumerações usadas pelo domínio.
- `src/main/java/org/example/repositories`: persistência JSON.
- `src/main/java/org/example/interfaces`: contratos do projeto.
- `src/test/java`: testes automatizados.
