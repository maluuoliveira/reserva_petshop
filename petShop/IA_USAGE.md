# Uso de inteligência artificial

## Implementação da persistência JSON

- **Objetivo:** o ChatGPT foi utilizado como responsável pelo apoio de
  implementação do salvamento e da restauração de entidades em arquivos JSON.
- **Partes afetadas:** `JsonRepository` e repositories específicos, com Jackson.
- **Verificação:** a aplicação foi compilada e a persistência/restauração de
  agendamento foi exercitada em teste automatizado.
- **Decisões da equipe:** os arquivos JSON e o mapeamento das referências entre
  entidades foram mantidos no código do projeto, permitindo inspeção direta.

## Criação da documentação e revisão

- **Objetivo:** o ChatGPT foi responsável por criar a documentação do projeto,
  incluindo o README final, decisões, diagrama e este registro de uso de IA, além
  de auxiliar na análise do enunciado, validações, testes e estratégias.
- **Partes afetadas:** `README.md`, documentação em `docs/` e sugestões para
  classes/testes do domínio.
- **Verificação:** comandos de compilação e a suíte Maven foram executados após
  alterações relevantes; decisões incorporadas foram comparadas com o código.
- **Decisões e correções da equipe:** as sugestões foram adaptadas ao domínio do
  pet shop; a equipe continua responsável por compreender, revisar e defender
  o código e as regras documentadas.
