# Plataforma de Reservas para Pet Shop

Projeto acadêmico em Java para gerenciar profissionais, tutores, pets, serviços,
recintos e agendamentos. Os dados são persistidos em arquivos JSON na pasta
`data/`.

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

Inicie a aplicação interativa pelo Maven, que inclui as dependências (como
Jackson) no classpath:

```bash
./mvnw exec:java
```

Use o menu numerado para cadastrar profissionais, tutores, pets, serviços e
recintos, criar e finalizar agendamentos ou consultar os cadastros. Para sair,
selecione `0`.

### Fluxo básico

1. Cadastre um veterinário e um tutor.
2. Cadastre um pet associado ao tutor.
3. Cadastre um serviço e um recinto.
4. Crie um agendamento selecionando os registros existentes.
5. Consulte os agendamentos para ver seus campos e status; finalize um quando
   o atendimento terminar.

O cadastro de profissional apresenta as opções do enum, mas atualmente apenas
veterinários têm entidade concreta suportada pela persistência JSON.

## Regras de agendamento e recinto

- Um recinto novo recebe automaticamente o status `DISPONIVEL`.
- Os status possíveis são `DISPONIVEL`, `OCUPADO` e `INTERDITADO`.
- Agendamentos só podem ser confirmados em recintos disponíveis.
- Ao agendar um pet com temperamento `REATIVO`, o recinto passa a `OCUPADO` e
  não aceita novos agendamentos.
- Ao finalizar esse agendamento, o recinto volta a `DISPONIVEL`. Pets com outro
  temperamento não alteram o status do recinto.
- A finalização registra o horário de fim e muda o status do agendamento para
  `FINALIZADO`.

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
