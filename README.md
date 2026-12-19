# 💈 Barbershop API

API REST para gerenciamento de uma barbearia, desenvolvida com Java e Spring Boot.

O projeto contempla o cadastro de clientes e barbeiros, a organização de serviços e agendamentos, o registro de pagamentos e o controle de produtos utilizados nos atendimentos.

> 🚧 Projeto em desenvolvimento. As funcionalidades abaixo representam o escopo planejado.

## Objetivo

Praticar o desenvolvimento de uma API REST com regras de negócio que vão além de um CRUD básico, explorando:

- Programação orientada a objetos.
- Arquitetura em camadas.
- Persistência de dados e relacionamentos com JPA.
- Validação de dados de entrada.
- Tratamento centralizado de exceções.
- Transações e integridade dos dados.
- Testes automatizados.
- Documentação e versionamento de código.

## Tecnologias

Tecnologias definidas para o projeto:

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- MySQL
- Lombok
- Maven
- Git e GitHub

Ferramentas previstas para etapas posteriores:

- Flyway para migrations.
- OpenAPI e Swagger UI para documentação dos endpoints.
- Spring Security para autenticação e autorização.
- Docker para execução em containers.
- GitHub Actions para automação de verificações.

## Funcionalidades

### Clientes

- [x] Cadastro, consulta e atualização.
- [x] Listagem com paginação e filtros por nome e status.
- [x] Ativação e desativação de cadastro.
- [ ] Consulta ao histórico de agendamentos.
- [ ] Consulta aos pontos de fidelidade.

### Barbeiros

- [ ] Cadastro, consulta e atualização.
- [ ] Configuração do percentual de comissão.
- [ ] Associação aos serviços que podem realizar.
- [ ] Cadastro de jornadas de trabalho.
- [ ] Consulta da agenda.
- [ ] Desativação de cadastro.

### Serviços

- [ ] Cadastro de serviços com preço e duração.
- [ ] Consulta e atualização.
- [ ] Desativação de serviços.
- [ ] Preservação dos valores contratados em agendamentos existentes.

### Agendamentos

- [ ] Criação de agendamento com um ou mais serviços.
- [ ] Validação das especialidades do barbeiro.
- [ ] Validação da jornada e da disponibilidade.
- [ ] Cálculo do valor total e do horário final.
- [ ] Confirmação, início, conclusão e cancelamento.
- [ ] Reagendamento.
- [ ] Consulta por cliente, barbeiro, período e status.

### Pagamentos

- [ ] Registro manual de pagamentos.
- [ ] Pagamento dividido entre diferentes formas.
- [ ] Consulta do valor pago e do saldo pendente.
- [ ] Registro de estorno.
- [ ] Validação da quitação antes da conclusão do atendimento.

> O registro de pagamentos será interno. Não haverá integração
> com bancos, operadoras de cartão ou provedores de pagamento.

### Estoque

- [ ] Cadastro e atualização de produtos.
- [ ] Registro de entradas de estoque.
- [ ] Registro de consumo durante os atendimentos.
- [ ] Validação de quantidade disponível.
- [ ] Consulta de produtos abaixo do estoque mínimo.

### Fidelidade, comissões e relatórios

- [ ] Concessão de pontos após a conclusão do atendimento.
- [ ] Histórico de movimentações de pontos.
- [ ] Cálculo de comissão por barbeiro.
- [ ] Relatórios de atendimentos e pagamentos por período.
- [ ] Consulta dos serviços mais realizados.
- [ ] Relatório de consumo de produtos.

## Principais regras de negócio

### Agendamentos

- Cada agendamento pertence a um cliente e a um barbeiro.
- Cada agendamento deve possuir pelo menos um serviço.
- O cliente, o barbeiro e os serviços devem estar ativos na criação.
- O barbeiro deve estar habilitado para todos os serviços selecionados.
- Não é permitido criar agendamentos no passado.
- O atendimento inteiro deve caber em um período da jornada do barbeiro.
- Um barbeiro não pode ter agendamentos com horários sobrepostos.
- Agendamentos cancelados não bloqueiam a agenda.
- Um atendimento pode começar exatamente no horário em que outro termina.

### Histórico dos serviços

- O nome, o preço e a duração dos serviços são registrados nos itens do agendamento.
- Alterações posteriores no cadastro do serviço não modificam esses registros.
- O percentual de comissão também é registrado no agendamento para preservar o histórico.

### Pagamentos e conclusão

- Um agendamento pode possuir vários pagamentos.
- O total confirmado não pode ultrapassar o valor do agendamento.
- Apenas pagamentos confirmados compõem o valor pago.
- Um atendimento só pode ser concluído após ser iniciado e estar totalmente pago.
- A conclusão não pode gerar pontos de fidelidade mais de uma vez.

### Estoque

- O consumo de produtos só pode ser registrado durante o atendimento.
- A quantidade consumida deve ser positiva.
- O estoque não pode ficar negativo.
- O registro do consumo e a baixa de estoque devem ocorrer na mesma transação.

## Fluxo de um agendamento

```mermaid
stateDiagram-v2
    [*] --> PENDENTE
    PENDENTE --> CONFIRMADO: Confirmar
    PENDENTE --> CANCELADO: Cancelar
    CONFIRMADO --> EM_ATENDIMENTO: Iniciar
    CONFIRMADO --> CANCELADO: Cancelar
    EM_ATENDIMENTO --> CONCLUIDO: Concluir após quitação
    CONCLUIDO --> [*]
    CANCELADO --> [*]
```

## Organização prevista

```text
src/main/java/<pacote-base>/
├── controller/
├── dto/
├── entity/
├── repository/
├── service/
├── exception/
├── enums/
└── config/
```

| Pacote | Responsabilidade |
|---|---|
| `controller` | Receber requisições HTTP e retornar respostas. |
| `dto` | Representar os dados de entrada e saída da API. |
| `entity` | Representar as entidades persistidas e seus comportamentos. |
| `repository` | Realizar o acesso aos dados. |
| `service` | Coordenar os casos de uso e as regras de negócio. |
| `exception` | Definir exceções e o tratamento centralizado de erros. |
| `enums` | Representar conjuntos de valores, como status e formas de pagamento. |
| `config` | Centralizar configurações da aplicação. |

## Execução local

As instruções completas de execução serão adicionadas após a configuração inicial
da aplicação e do banco de dados.

Pré-requisitos previstos:

- JDK 21.
- MySQL.
- Git.

O Maven Wrapper será mantido no repositório para executar os comandos do projeto
sem exigir uma instalação global do Maven.

### Configuração do banco

A aplicação utilizará um banco MySQL chamado `barbershop`.

A configuração de conexão deverá utilizar variáveis de ambiente:

| Variável | Finalidade | Exemplo local |
|---|---|---|
| `DB_URL` | URL JDBC do banco | `jdbc:mysql://localhost:3306/barbershop` |
| `DB_USERNAME` | Usuário do banco | `barbershop_app` |
| `DB_PASSWORD` | Senha do banco | Definida no ambiente local |

> Senhas e outras credenciais reais não devem ser adicionadas ao repositório.

## Testes

Os testes serão implementados ao longo do desenvolvimento, com foco em:

- Cálculos de valores, duração e comissão.
- Conflitos de horário.
- Validação das jornadas de trabalho.
- Transições de status.
- Pagamentos parciais e quitação.
- Consumo e disponibilidade de estoque.
- Preservação dos dados históricos.
- Integridade das operações transacionais.

## Documentação da API

A documentação dos endpoints será disponibilizada com OpenAPI e Swagger UI
em uma etapa posterior.

### Clientes

Com a API rodando localmente, use `http://localhost:8080` como URL base.

| Método | Rota | Sucesso |
|---|---|---|
| `POST` | `/v1/customers` | `201 Created` com o cliente cadastrado |
| `GET` | `/v1/customers/{id}` | `200 OK` com o cliente |
| `GET` | `/v1/customers` | `200 OK` com a listagem paginada |
| `PUT` | `/v1/customers/{id}` | `200 OK` com o cliente atualizado |
| `PATCH` | `/v1/customers/{id}/activate` | `204 No Content` |
| `PATCH` | `/v1/customers/{id}/deactivate` | `204 No Content` |

#### Cadastro e atualização

Envie `Content-Type: application/json` e os campos `name`, `phone` e `email` no corpo do `POST` ou do `PUT`.

```json
{
  "name": "Ana Ribeiro",
  "phone": "85955550101",
  "email": "ana.ribeiro@example.com"
}
```

Exemplo de resposta do cadastro:

```json
{
  "id": 1,
  "name": "Ana Ribeiro",
  "phone": "85955550101",
  "email": "ana.ribeiro@example.com",
  "registrationDate": "2026-12-17",
  "loyaltyPoints": 0,
  "active": true
}
```

A API define a data de cadastro, inicializa os pontos em zero e cria o cliente como ativo. O `PUT` atualiza nome, telefone e e-mail, preservando os demais campos.

#### Listagem paginada

```http
GET /v1/customers?name=ana&active=true&page=0&size=10
```

| Parâmetro | Comportamento |
|---|---|
| `name` | Opcional. Filtra pelo início do nome, sem distinguir maiúsculas de minúsculas. |
| `active` | Opcional. Use `true` para ativos ou `false` para inativos. Ao omitir, a lista inclui ambos. |
| `page` | Número da página, começando em `0`. O padrão é `0`. |
| `size` | Quantidade máxima de clientes por página. O padrão é `10`. |

Quando enviados juntos, `name` e `active` precisam corresponder ao mesmo cliente. A ordenação padrão é por `id` crescente. A resposta traz os clientes em `content` e os totais em `totalElements` e `totalPages`. Uma busca sem correspondências retorna `200 OK` com `content: []`.

#### Ativação, desativação e erros

Os dois endpoints de status dispensam corpo na requisição e preservam o cadastro. Repetir a operação para um cliente que já está no estado solicitado retorna `204 No Content`.

- `400 Bad Request` no cadastro quando o e-mail já está em uso.
- `404 Not Found` quando o ID não existe na consulta, atualização, ativação ou desativação.
- `409 Conflict` na atualização quando o e-mail ou telefone pertence a outro cliente. O cliente pode manter os próprios dados de contato.

## Escopo inicial

A primeira versão será voltada para uma única barbearia.

Algumas possibilidades de evolução são:

- Gerenciamento de múltiplas unidades.
- Integração com provedores de pagamento.
- Notificações de confirmação e lembretes.
- Venda de produtos.
- Interface web para clientes e funcionários.

## Autor

Desenvolvido por **Walasse Costa Silva** como projeto de estudo e portfólio.

## Licença

Este projeto está licenciado sob a licença MIT.
Consulte o arquivo [LICENSE](./LICENSE) para mais informações.
