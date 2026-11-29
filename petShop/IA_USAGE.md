# Uso de inteligência artificial

## Apoio à persistência JSON

- **Objetivo:** obter apoio para implementar salvamento e restauração de entidades
  em JSON por meio de repositories.
- **Partes afetadas:** `JsonRepository` e repositories específicos, com Jackson.
- **Verificação:** a aplicação foi compilada e a persistência/restauração de
  agendamento foi exercitada em teste automatizado.
- **Decisões da equipe:** os arquivos JSON e o mapeamento das referências entre
  entidades foram mantidos no código do projeto, permitindo inspeção direta.

## Apoio à documentação e revisão

- **Objetivo:** gerar e revisar o README e auxiliar na análise do enunciado,
  validações, testes, estratégias e diagrama.
- **Partes afetadas:** `README.md`, documentação em `docs/` e sugestões para
  classes/testes do domínio.
- **Verificação:** comandos de compilação e a suíte Maven foram executados após
  alterações relevantes; decisões incorporadas foram comparadas com o código.
- **Decisões e correções da equipe:** as sugestões foram adaptadas ao domínio do
  pet shop; a equipe continua responsável por compreender, revisar e defender
  o código e as regras documentadas.
