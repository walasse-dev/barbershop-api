# Barbershop API

API REST para gerenciar clientes, barbeiros, serviços, agendamentos,
pagamentos e estoque de uma barbearia.

## 1. Definição do projeto

- [x] Definir o nome do projeto.
- [x] Criar o repositório `barbershop-api` no GitHub.
- [x] Adicionar uma descrição ao repositório.
- [x] Definir a licença do projeto.
- [x] Criar o arquivo `README.md`.
- [x] Adicionar este checklist ao arquivo `CHECKLIST.md`.
- [x] Definir se o código será escrito em inglês ou português. (será em inglês)
- [x] Manter o idioma escolhido nos nomes de classes, métodos e atributos.
- [x] Definir um padrão para as mensagens de commit.
- [x] Definir que a primeira versão atenderá uma única barbearia.
- [x] Definir que cada agendamento terá um cliente e um barbeiro.
- [x] Definir que cada agendamento poderá conter vários serviços.
- [x] Definir que cada agendamento poderá ter vários pagamentos.
- [x] Definir que o estoque será utilizado para consumo interno.
- [x] Deixar a venda de produtos para uma evolução futura.

## 2. Criação do projeto

- [x] Gerar o projeto pelo Spring Initializr.
- [x] Selecionar Maven.
- [x] Selecionar Java.
- [x] Selecionar uma versão estável do Spring Boot.
- [x] Selecionar Java 21.
- [x] Selecionar empacotamento Jar.
- [x] Definir o Group.
- [x] Definir o Artifact como `barbershop-api`.
- [x] Adicionar Spring Web.
- [x] Adicionar Spring Data JPA.
- [x] Adicionar Validation.
- [x] Adicionar MySQL Driver.
- [x] Adicionar Lombok.
- [x] Adicionar DevTools, caso queira.
- [x] Extrair e abrir o projeto na IDE.
- [x] Conferir se a IDE está utilizando o JDK correto.
- [x] Conferir se o Maven consegue resolver as dependências.
- [x] Executar a aplicação inicialmente.
- [x] Manter os arquivos do Maven Wrapper no repositório.
>
> OBS: se a aplicação não iniciar por falta de configuração do banco,
> deve-se configurar a conexão nas próximas etapas.

## 3. Organização dos pacotes

- [ ] Criar o pacote `controller`.
- [ ] Criar o pacote `dto`.
- [ ] Criar o pacote `entity`.
- [ ] Criar o pacote `repository`.
- [ ] Criar o pacote `service`.
- [ ] Criar o pacote `exception`.
- [ ] Criar o pacote `enums`.
- [ ] Criar o pacote `config`.
- [ ] Separar DTOs de entrada e saída.
- [ ] Manter a classe principal acima dos demais pacotes.
- [ ] Evitar colocar regras de negócio nos controllers.
- [ ] Evitar retornar entidades JPA diretamente nos endpoints.
- [ ] Evitar criar classes genéricas antes de existir uma necessidade concreta.

## 4. Configuração do MySQL

- [ ] Instalar o MySQL ou executá-lo em um container.
- [ ] Criar o banco `barbershop`.
- [ ] Criar um usuário específico para a aplicação.
- [ ] Conceder ao usuário as permissões necessárias.
- [ ] Configurar a URL JDBC do MySQL.
- [ ] Configurar o usuário do banco.
- [ ] Configurar a senha do banco.
- [ ] Utilizar variáveis de ambiente para credenciais.
- [ ] Conferir a conexão da aplicação com o MySQL.
- [ ] Definir a estratégia de criação e atualização das tabelas.
- [ ] Desabilitar Open Session in View com `spring.jpa.open-in-view=false`.
- [ ] Habilitar logs SQL apenas quando forem úteis no desenvolvimento.
- [ ] Criar uma configuração específica para testes.
- [ ] Não utilizar o banco de desenvolvimento nos testes automatizados.
- [ ] Não versionar senhas ou credenciais reais.

> OBS: uma URL básica segue o formato:
> `jdbc:mysql://localhost:3306/barbershop`
>
> OBS: se utilizar `ddl-auto=update` durante os primeiros exercícios,
> migre para migrations antes de tratar o banco como uma estrutura estável.
> Com migrations, utilize `ddl-auto=validate`.

## 5. Decisões de modelagem

- [ ] Revisar o diagrama de classes.
- [ ] Definir a estratégia de geração dos identificadores.
- [ ] Utilizar a mesma estratégia de identificadores nas entidades.
- [ ] Utilizar `BigDecimal` para valores monetários.
- [ ] Definir precisão e escala das colunas monetárias.
- [ ] Utilizar `LocalDate` para datas sem horário.
- [ ] Utilizar `LocalTime` para horários sem data.
- [ ] Utilizar `LocalDateTime` para os horários locais dos agendamentos.
- [ ] Documentar o fuso horário adotado pela barbearia.
- [ ] Persistir enums como texto com `EnumType.STRING`.
- [ ] Definir os campos obrigatórios de cada entidade.
- [ ] Definir limites de tamanho para campos de texto.
- [ ] Definir quais dados precisam ser únicos.
- [ ] Criar restrições correspondentes no banco.
- [ ] Definir quais cadastros serão desativados em vez de excluídos.
- [ ] Evitar exclusões que apaguem o histórico de atendimentos.
- [ ] Definir uma política de arredondamento para dinheiro.
- [ ] Definir que a comissão será calculada sobre o total dos serviços.
- [ ] Definir que o percentual de comissão será registrado no agendamento.
- [ ] Adiar descontos monetários até a implementação básica estar concluída.

> OBS: a herança de `Pessoa` é opcional. Se mantiver essa classe,
> decida como ela será mapeada no JPA.
>
> OBS: `@MappedSuperclass` compartilha atributos, mas não cria uma entidade
> Pessoa consultável. Uma hierarquia com `@Inheritance` tem outro propósito.

## 6. Entidades iniciais

### Cliente

- [ ] Criar a entidade `Cliente`.
- [ ] Adicionar identificador.
- [ ] Adicionar nome.
- [ ] Adicionar telefone.
- [ ] Adicionar email.
- [ ] Adicionar data de cadastro.
- [ ] Adicionar pontos de fidelidade.
- [ ] Adicionar indicador de cadastro ativo.
- [ ] Inicializar os pontos de fidelidade com zero.
- [ ] Criar métodos para adicionar e resgatar pontos.
- [ ] Impedir que os pontos fiquem negativos.

### Barbeiro

- [ ] Criar a entidade `Barbeiro`.
- [ ] Adicionar identificador.
- [ ] Adicionar nome.
- [ ] Adicionar telefone.
- [ ] Adicionar email.
- [ ] Adicionar percentual de comissão.
- [ ] Adicionar indicador de cadastro ativo.
- [ ] Adicionar relacionamento com especialidades.
- [ ] Adicionar relacionamento com jornadas de trabalho.
- [ ] Validar percentual entre zero e cem.
- [ ] Criar método para verificar se realiza determinado serviço.

### Serviço

- [ ] Criar a entidade `Servico`.
- [ ] Adicionar identificador.
- [ ] Adicionar nome.
- [ ] Adicionar descrição opcional.
- [ ] Adicionar preço.
- [ ] Adicionar duração em minutos.
- [ ] Adicionar indicador de cadastro ativo.
- [ ] Impedir preço negativo ou zero, conforme a regra escolhida.
- [ ] Impedir duração menor ou igual a zero.

### Jornada de trabalho

- [ ] Criar a entidade `JornadaTrabalho`.
- [ ] Adicionar identificador.
- [ ] Adicionar barbeiro.
- [ ] Adicionar dia da semana.
- [ ] Adicionar horário inicial.
- [ ] Adicionar horário final.
- [ ] Impedir que o horário final seja anterior ou igual ao inicial.
- [ ] Permitir mais de um período no mesmo dia.
- [ ] Impedir sobreposição de jornadas do mesmo barbeiro.
- [ ] Considerar inicialmente jornadas que começam e terminam no mesmo dia.

> OBS: dois períodos, como 08h–12h e 13h–18h, permitem representar
> o intervalo de almoço sem adicionar campos específicos para ele.

## 7. Uso de JPA e Lombok

- [ ] Adicionar `@Entity` nas entidades.
- [ ] Definir as tabelas com nomes consistentes.
- [ ] Configurar `@Id` e a geração dos identificadores.
- [ ] Garantir construtor sem argumentos exigido pelo JPA.
- [ ] Usar Lombok apenas onde facilitar a leitura.
- [ ] Evitar `@Data` automaticamente em entidades.
- [ ] Evitar setters públicos para atributos controlados por regras.
- [ ] Evitar relacionamentos em `toString()`.
- [ ] Definir `equals()` e `hashCode()` com cuidado.
- [ ] Configurar o lado proprietário de cada relacionamento.
- [ ] Utilizar `mappedBy` onde necessário.
- [ ] Definir cascatas individualmente.
- [ ] Evitar `CascadeType.ALL` em todos os relacionamentos.
- [ ] Não propagar remoção de agendamentos para clientes ou barbeiros.
- [ ] Utilizar `orphanRemoval` apenas quando a exclusão do filho fizer sentido.
- [ ] Manter ambos os lados sincronizados em relações bidirecionais.
- [ ] Criar relacionamentos bidirecionais apenas quando forem necessários.

## 8. Repositórios

- [ ] Criar `ClienteRepository`.
- [ ] Criar `BarbeiroRepository`.
- [ ] Criar `ServicoRepository`.
- [ ] Criar `JornadaTrabalhoRepository`.
- [ ] Estender `JpaRepository` nas interfaces.
- [ ] Implementar buscas por nome quando necessário.
- [ ] Implementar consultas de cadastros ativos.
- [ ] Implementar verificações de unicidade escolhidas.
- [ ] Utilizar paginação nas listagens.
- [ ] Definir ordenação padrão.
- [ ] Evitar carregar todas as linhas para filtrar em Java.

> OBS: com Spring Data JPA, você normalmente não cria manualmente
> classes de implementação para os métodos comuns dos repositórios.

## 9. DTOs e validação de entrada

- [ ] Criar DTO de cadastro de cliente.
- [ ] Criar DTO de atualização de cliente.
- [ ] Criar DTO de resposta de cliente.
- [ ] Criar DTO de cadastro de barbeiro.
- [ ] Criar DTO de atualização de barbeiro.
- [ ] Criar DTO de resposta de barbeiro.
- [ ] Criar DTO de cadastro de serviço.
- [ ] Criar DTO de atualização de serviço.
- [ ] Criar DTO de resposta de serviço.
- [ ] Criar DTOs de jornada de trabalho.
- [ ] Utilizar records nos DTOs quando fizer sentido.
- [ ] Aplicar `@NotBlank` em textos obrigatórios.
- [ ] Aplicar `@NotNull` em valores obrigatórios.
- [ ] Aplicar `@Email` no campo de email.
- [ ] Aplicar `@Size` nos limites de texto e coleções.
- [ ] Aplicar `@Positive` nos valores estritamente positivos.
- [ ] Aplicar `@PositiveOrZero` onde zero for permitido.
- [ ] Aplicar limites apropriados em percentuais.
- [ ] Utilizar `@Valid` nos corpos de requisição.
- [ ] Utilizar validação em objetos internos dos DTOs.
- [ ] Padronizar mensagens de validação.
- [ ] Normalizar espaços de nomes e emails.
- [ ] Definir uma regra clara para normalização de telefone.

> OBS: `@Email` sozinho não torna um campo obrigatório.
> Combine com `@NotBlank` caso o email seja obrigatório.

## 10. CRUD de clientes

- [ ] Implementar cadastro de cliente.
- [ ] Implementar busca por identificador.
- [ ] Implementar listagem paginada.
- [ ] Implementar filtro por nome.
- [ ] Implementar atualização.
- [ ] Implementar desativação.
- [ ] Retornar erro para cliente inexistente.
- [ ] Impedir novos agendamentos para cliente inativo.
- [ ] Preservar os agendamentos históricos ao desativar o cliente.
- [ ] Validar os campos obrigatórios.
- [ ] Testar o cadastro pelo cliente HTTP escolhido.
- [ ] Documentar os endpoints no README.

## 11. CRUD de barbeiros

- [ ] Implementar cadastro de barbeiro.
- [ ] Implementar busca por identificador.
- [ ] Implementar listagem paginada.
- [ ] Implementar filtro por nome.
- [ ] Implementar atualização.
- [ ] Implementar desativação.
- [ ] Implementar associação de especialidades.
- [ ] Implementar remoção de especialidades.
- [ ] Impedir especialidades duplicadas.
- [ ] Implementar cadastro de jornadas.
- [ ] Implementar atualização de jornadas.
- [ ] Implementar remoção de jornadas.
- [ ] Validar jornadas sobrepostas.
- [ ] Definir como alterações de jornada afetam agendamentos existentes.
- [ ] Impedir que alterações deixem agendamentos futuros inválidos.
- [ ] Impedir novos agendamentos para barbeiro inativo.
- [ ] Definir como tratar a desativação com agendamentos futuros.

## 12. CRUD de serviços

- [ ] Implementar cadastro de serviço.
- [ ] Implementar busca por identificador.
- [ ] Implementar listagem paginada.
- [ ] Implementar atualização de preço.
- [ ] Implementar atualização de duração.
- [ ] Implementar desativação.
- [ ] Impedir inclusão de serviço inativo em novos agendamentos.
- [ ] Preservar serviços utilizados no histórico.
- [ ] Garantir que alterações de preço não modifiquem agendamentos existentes.
- [ ] Garantir que alterações de duração não modifiquem agendamentos existentes.

## 13. Modelagem dos agendamentos

- [ ] Criar a entidade `Agendamento`.
- [ ] Adicionar identificador.
- [ ] Adicionar cliente.
- [ ] Adicionar barbeiro.
- [ ] Adicionar data e horário inicial.
- [ ] Adicionar status.
- [ ] Adicionar observação opcional.
- [ ] Adicionar itens de serviço.
- [ ] Adicionar data de criação.
- [ ] Registrar o percentual de comissão combinado.
- [ ] Criar a entidade `ItemAgendamento`.
- [ ] Relacionar o item ao agendamento.
- [ ] Relacionar o item ao serviço.
- [ ] Registrar o nome do serviço no item.
- [ ] Registrar o preço do serviço no item.
- [ ] Registrar a duração do serviço no item.
- [ ] Criar o enum `StatusAgendamento`.
- [ ] Adicionar `PENDENTE`.
- [ ] Adicionar `CONFIRMADO`.
- [ ] Adicionar `EM_ATENDIMENTO`.
- [ ] Adicionar `CONCLUIDO`.
- [ ] Adicionar `CANCELADO`.
- [ ] Implementar cálculo do total.
- [ ] Implementar cálculo da duração.
- [ ] Implementar cálculo do horário final.

## 14. Criação de agendamentos

- [ ] Criar DTO de criação de agendamento.
- [ ] Receber identificador do cliente.
- [ ] Receber identificador do barbeiro.
- [ ] Receber identificadores dos serviços.
- [ ] Receber data e horário inicial.
- [ ] Receber observação opcional.
- [ ] Validar se o cliente existe e está ativo.
- [ ] Validar se o barbeiro existe e está ativo.
- [ ] Validar se todos os serviços existem e estão ativos.
- [ ] Exigir pelo menos um serviço.
- [ ] Rejeitar serviços repetidos no mesmo agendamento.
- [ ] Validar se o barbeiro realiza todos os serviços.
- [ ] Impedir agendamento no passado.
- [ ] Validar se o atendimento inteiro cabe em uma jornada.
- [ ] Validar se não existe conflito de horário.
- [ ] Desconsiderar agendamentos cancelados no bloqueio da agenda.
- [ ] Permitir início exatamente no término de outro atendimento.
- [ ] Copiar preço, nome e duração dos serviços para os itens.
- [ ] Definir o status inicial como `PENDENTE`.
- [ ] Salvar agendamento e itens na mesma transação.

> OBS: há sobreposição quando:
> `novoInicio < fimExistente && novoFim > inicioExistente`
>
> OBS: inicialmente, tanto agendamentos pendentes quanto confirmados
> devem reservar o horário. Uma expiração automática pode ser adicionada depois.

## 15. Alterações e transições de status

- [ ] Permitir confirmação de agendamento pendente.
- [ ] Permitir início de agendamento confirmado.
- [ ] Permitir conclusão de agendamento em atendimento.
- [ ] Permitir cancelamento de agendamento pendente.
- [ ] Permitir cancelamento de agendamento confirmado.
- [ ] Impedir cancelamento de agendamento em atendimento.
- [ ] Impedir cancelamento de agendamento concluído.
- [ ] Impedir confirmação de agendamento cancelado.
- [ ] Impedir início repetido do atendimento.
- [ ] Impedir conclusão repetida.
- [ ] Permitir alteração de serviços apenas enquanto pendente.
- [ ] Recalcular duração e total após alteração de serviços.
- [ ] Revalidar conflitos após alteração de serviços.
- [ ] Permitir reagendamento apenas enquanto pendente ou confirmado.
- [ ] Revalidar jornada e disponibilidade ao reagendar.
- [ ] Excluir o próprio agendamento da consulta de conflitos ao reagendar.
- [ ] Impedir alterações financeiras após o primeiro pagamento confirmado.
- [ ] Registrar data de início do atendimento.
- [ ] Registrar data de conclusão.
- [ ] Registrar motivo de cancelamento, se informado.

## 16. Consultas da agenda

- [ ] Buscar agendamento por identificador.
- [ ] Listar agendamentos com paginação.
- [ ] Filtrar por cliente.
- [ ] Filtrar por barbeiro.
- [ ] Filtrar por status.
- [ ] Filtrar por período.
- [ ] Listar agenda diária de um barbeiro.
- [ ] Listar histórico de um cliente.
- [ ] Ordenar por data e horário.
- [ ] Criar DTO resumido para listagens.
- [ ] Criar DTO detalhado para consulta individual.
- [ ] Retornar horário final calculado.
- [ ] Retornar total dos serviços.
- [ ] Retornar valor pago.
- [ ] Retornar saldo pendente.

## 17. Pagamentos

- [ ] Criar a entidade `Pagamento`.
- [ ] Adicionar identificador.
- [ ] Relacionar ao agendamento.
- [ ] Adicionar valor.
- [ ] Adicionar forma de pagamento.
- [ ] Adicionar status.
- [ ] Adicionar data de confirmação.
- [ ] Criar o enum `FormaPagamento`.
- [ ] Adicionar PIX.
- [ ] Adicionar dinheiro.
- [ ] Adicionar cartão de débito.
- [ ] Adicionar cartão de crédito.
- [ ] Criar o enum `StatusPagamento`.
- [ ] Adicionar pendente, confirmado e estornado.
- [ ] Criar DTO de registro de pagamento.
- [ ] Criar DTO de resposta de pagamento.
- [ ] Impedir valores menores ou iguais a zero.
- [ ] Permitir pagamentos parciais.
- [ ] Somar apenas pagamentos confirmados no valor pago.
- [ ] Impedir pagamentos acima do saldo restante.
- [ ] Impedir pagamento em agendamento cancelado.
- [ ] Permitir confirmação apenas em pagamento pendente.
- [ ] Impedir confirmação duplicada.
- [ ] Permitir estorno apenas de pagamento confirmado.
- [ ] Impedir estorno duplicado.
- [ ] Recalcular o saldo após estorno.
- [ ] Exigir quitação para concluir o atendimento.
- [ ] Impedir cancelamento enquanto houver valor confirmado não estornado.
- [ ] Registrar pagamentos e alterações de saldo em transação.

> OBS: na primeira versão, o pagamento pode ser apenas um registro manual.
> Registrar PIX na API não significa integrar com um banco ou processar PIX.
>
> OBS: estornar um registro interno também não devolve dinheiro automaticamente.

## 18. Estoque e produtos

- [ ] Criar a entidade `Produto`.
- [ ] Adicionar identificador.
- [ ] Adicionar nome.
- [ ] Adicionar descrição opcional.
- [ ] Adicionar unidade de consumo.
- [ ] Adicionar quantidade em estoque.
- [ ] Adicionar estoque mínimo.
- [ ] Adicionar indicador de cadastro ativo.
- [ ] Implementar cadastro de produto.
- [ ] Implementar consulta por identificador.
- [ ] Implementar listagem paginada.
- [ ] Implementar atualização cadastral.
- [ ] Implementar desativação.
- [ ] Impedir estoque inicial negativo.
- [ ] Impedir estoque mínimo negativo.
- [ ] Criar operação específica de entrada de estoque.
- [ ] Criar operação específica de saída de estoque.
- [ ] Exigir quantidade positiva nas movimentações.
- [ ] Impedir saída acima da quantidade disponível.
- [ ] Listar produtos abaixo do estoque mínimo.
- [ ] Evitar alterar estoque por um setter genérico.

> OBS: comece com quantidades inteiras em uma unidade definida.
> Exemplos: unidades de lâmina ou mililitros de produto.

## 19. Consumo de produtos no atendimento

- [ ] Criar a entidade `ConsumoProduto`.
- [ ] Relacionar o consumo ao agendamento.
- [ ] Relacionar o consumo ao produto.
- [ ] Adicionar quantidade utilizada.
- [ ] Adicionar data de registro.
- [ ] Criar DTO de registro de consumo.
- [ ] Exigir quantidade positiva.
- [ ] Validar se o produto existe e está ativo.
- [ ] Permitir consumo apenas durante o atendimento.
- [ ] Validar estoque disponível.
- [ ] Descontar o estoque ao registrar o consumo.
- [ ] Salvar consumo e baixa de estoque na mesma transação.
- [ ] Listar produtos consumidos por agendamento.
- [ ] Impedir edição silenciosa de consumos já registrados.
- [ ] Definir uma operação de correção que preserve o histórico.

## 20. Fidelidade

- [ ] Definir a regra de geração de pontos.
- [ ] Definir se pontos dependem do valor ou da quantidade de atendimentos.
- [ ] Documentar a regra de arredondamento.
- [ ] Conceder pontos apenas após conclusão.
- [ ] Impedir concessão duplicada.
- [ ] Não conceder pontos para agendamentos cancelados.
- [ ] Criar consulta de saldo de pontos.
- [ ] Registrar o motivo de cada crédito de pontos.
- [ ] Registrar o motivo de cada débito de pontos.
- [ ] Criar histórico de movimentações de pontos.
- [ ] Impedir resgate acima do saldo.
- [ ] Definir uma recompensa antes de implementar resgate.
- [ ] Definir como estornos posteriores afetam os pontos.

> OBS: você pode implementar primeiro apenas acúmulo e consulta.
> O resgate envolve regras adicionais, especialmente se virar desconto.

## 21. Comissões

- [ ] Utilizar o percentual registrado no agendamento.
- [ ] Calcular comissão somente para atendimentos concluídos.
- [ ] Definir a regra de arredondamento.
- [ ] Impedir alteração retroativa por mudança no cadastro do barbeiro.
- [ ] Criar consulta de comissão por barbeiro e período.
- [ ] Exibir atendimentos considerados no cálculo.
- [ ] Definir como estornos posteriores afetam a comissão.
- [ ] Documentar que comissão calculada não significa comissão paga.

## 22. Tratamento de exceções

- [ ] Criar exceção de recurso não encontrado.
- [ ] Criar exceção de regra de negócio.
- [ ] Criar exceção de conflito de horário.
- [ ] Criar exceção de estoque insuficiente.
- [ ] Criar exceção de transição de status inválida.
- [ ] Criar tratamento global com `@RestControllerAdvice`.
- [ ] Tratar erros de validação dos DTOs.
- [ ] Tratar identificadores com formato inválido.
- [ ] Tratar enums inválidos.
- [ ] Tratar JSON malformado.
- [ ] Tratar violações de unicidade.
- [ ] Padronizar o corpo das respostas de erro.
- [ ] Incluir status HTTP.
- [ ] Incluir mensagem compreensível.
- [ ] Incluir caminho da requisição.
- [ ] Incluir detalhes dos campos inválidos quando aplicável.
- [ ] Não expor stack traces ou mensagens SQL ao consumidor.
- [ ] Registrar detalhes técnicos no log.

## 23. Padrão HTTP

- [ ] Utilizar `POST` para criação de recursos.
- [ ] Retornar `201 Created` após criação.
- [ ] Incluir `Location` quando houver uma URI para o recurso criado.
- [ ] Utilizar `GET` para consultas.
- [ ] Retornar `200 OK` em consultas bem-sucedidas.
- [ ] Retornar lista vazia para consultas sem resultados.
- [ ] Retornar `404 Not Found` para recurso individual inexistente.
- [ ] Definir se atualização será completa com `PUT` ou parcial com `PATCH`.
- [ ] Não tratar `PUT` como parcial sem documentar essa decisão.
- [ ] Retornar `400 Bad Request` para entradas inválidas.
- [ ] Retornar `409 Conflict` para conflitos com o estado atual.
- [ ] Utilizar `204 No Content` apenas quando não houver corpo.
- [ ] Padronizar nomes de rotas no plural.
- [ ] Padronizar a representação de datas e horários.
- [ ] Padronizar o formato das respostas paginadas.
- [ ] Limitar o tamanho máximo de página.
- [ ] Definir campos permitidos para ordenação.

## 24. Transações e concorrência

- [ ] Utilizar `@Transactional` nas operações que precisam ser atômicas.
- [ ] Garantir rollback se a criação de itens falhar.
- [ ] Garantir rollback se uma baixa de estoque falhar.
- [ ] Garantir que pagamentos simultâneos não ultrapassem o total.
- [ ] Garantir que consumos simultâneos não gerem estoque negativo.
- [ ] Garantir que requisições simultâneas não reservem o mesmo horário.
- [ ] Escolher uma estratégia de bloqueio para reserva de agenda.
- [ ] Considerar bloquear o registro do barbeiro durante a reserva.
- [ ] Utilizar a mesma estratégia ao criar e reagendar.
- [ ] Considerar controle de versão com `@Version` em atualizações.
- [ ] Tratar conflitos de concorrência com uma resposta compreensível.
- [ ] Testar as condições de concorrência relevantes.

> OBS: consultar disponibilidade e depois salvar não impede, sozinho,
> dois agendamentos simultâneos no mesmo horário.
>
> OBS: `@Version` no novo agendamento não protege contra duas inserções
> diferentes. A reserva precisa coordenar o acesso a um recurso compartilhado.

## 25. Relatórios

- [ ] Criar relatório de atendimentos por período.
- [ ] Criar relatório de atendimentos por barbeiro.
- [ ] Criar relatório de serviços mais realizados.
- [ ] Criar relatório de clientes com mais atendimentos.
- [ ] Criar relatório de agendamentos cancelados.
- [ ] Criar relatório de produtos abaixo do estoque mínimo.
- [ ] Criar relatório de produtos consumidos.
- [ ] Criar relatório de comissões.
- [ ] Separar valor de serviços concluídos de pagamentos recebidos.
- [ ] Definir qual data cada relatório considera.
- [ ] Definir como estornos entram nos relatórios financeiros.
- [ ] Validar início e fim do período.
- [ ] Tratar períodos sem resultados.
- [ ] Realizar agregações no banco quando apropriado.
- [ ] Evitar carregar todos os agendamentos para calcular totais em Java.

## 26. Migrations

- [ ] Adicionar Flyway e o suporte ao MySQL compatível com o projeto.
- [ ] Criar migration inicial.
- [ ] Criar tabelas de clientes, barbeiros e serviços.
- [ ] Criar tabelas de especialidades e jornadas.
- [ ] Criar tabelas de agendamentos e itens.
- [ ] Criar tabela de pagamentos.
- [ ] Criar tabelas de produtos e consumos.
- [ ] Criar tabelas de fidelidade, caso implementadas.
- [ ] Definir chaves estrangeiras.
- [ ] Definir restrições de unicidade.
- [ ] Criar índices para filtros frequentes.
- [ ] Utilizar `ddl-auto=validate`.
- [ ] Testar migrations em um banco vazio.
- [ ] Não editar migrations já aplicadas em ambientes compartilhados.
- [ ] Criar novas migrations para alterações posteriores.
- [ ] Separar dados de demonstração dos dados de produção.

## 27. Testes de regras de negócio

- [ ] Testar cálculo do total de serviços.
- [ ] Testar cálculo da duração e do horário final.
- [ ] Testar preservação do preço contratado.
- [ ] Testar preservação da duração contratada.
- [ ] Testar serviço fora das especialidades do barbeiro.
- [ ] Testar agendamento no passado.
- [ ] Testar atendimento fora da jornada.
- [ ] Testar atendimento atravessando intervalo de almoço.
- [ ] Testar sobreposição parcial de horários.
- [ ] Testar sobreposição total de horários.
- [ ] Testar horários exatamente adjacentes.
- [ ] Testar reagendamento sem conflito com o próprio registro.
- [ ] Testar transições de status permitidas.
- [ ] Testar transições de status proibidas.
- [ ] Testar conclusão com saldo pendente.
- [ ] Testar pagamento dividido.
- [ ] Testar pagamento acima do saldo.
- [ ] Testar confirmação e estorno duplicados.
- [ ] Testar consumo com estoque suficiente.
- [ ] Testar consumo com estoque insuficiente.
- [ ] Testar comissão com arredondamento.
- [ ] Testar concessão única de pontos.

## 28. Testes de integração

- [ ] Preparar um MySQL isolado para testes.
- [ ] Considerar Testcontainers para iniciar o banco dos testes.
- [ ] Testar consultas de conflito de horário.
- [ ] Testar filtros e paginação.
- [ ] Testar persistência dos relacionamentos.
- [ ] Testar restrições do banco.
- [ ] Testar rollback de operações compostas.
- [ ] Testar criação de cliente pelo endpoint.
- [ ] Testar resposta para DTO inválido.
- [ ] Testar resposta para recurso inexistente.
- [ ] Testar fluxo completo de agendamento.
- [ ] Testar pagamento e conclusão.
- [ ] Testar consumo e baixa de estoque.
- [ ] Testar migrations no banco de testes.
- [ ] Executar a suíte pelo Maven Wrapper.

> OBS: priorize testes de regras, consultas e fluxos importantes.
> Não é necessário testar getters gerados pelo Lombok.

## 29. Documentação da API

- [ ] Adicionar springdoc-openapi compatível com a versão do Spring Boot.
- [ ] Configurar título e descrição da API.
- [ ] Agrupar endpoints por funcionalidade.
- [ ] Documentar parâmetros de filtros.
- [ ] Documentar paginação e ordenação.
- [ ] Adicionar exemplos de requisição.
- [ ] Adicionar exemplos de resposta.
- [ ] Documentar respostas de erro.
- [ ] Documentar os valores possíveis dos enums.
- [ ] Documentar o formato de datas e horários.
- [ ] Documentar o fuso horário da agenda.
- [ ] Documentar as transições de status.
- [ ] Conferir se a documentação corresponde ao comportamento real.
- [ ] Exportar uma coleção do Postman ou equivalente, se utilizar.

## 30. Autenticação e autorização — etapa posterior

- [ ] Adicionar Spring Security.
- [ ] Criar um modelo de usuário separado dos dados de cliente e barbeiro.
- [ ] Definir como usuários se vinculam aos cadastros existentes.
- [ ] Definir perfis de administrador, recepção, barbeiro e cliente.
- [ ] Escolher a estratégia de autenticação.
- [ ] Armazenar senhas com um algoritmo apropriado via `PasswordEncoder`.
- [ ] Criar endpoint de autenticação.
- [ ] Proteger operações administrativas.
- [ ] Permitir que clientes consultem apenas os próprios agendamentos.
- [ ] Permitir que barbeiros consultem apenas os dados autorizados.
- [ ] Retornar `401` quando faltar autenticação válida.
- [ ] Retornar `403` quando faltar permissão.
- [ ] Não retornar hashes de senha.
- [ ] Testar acesso a recursos de outros usuários.
- [ ] Configurar CORS apenas se houver um consumidor em outra origem.
- [ ] Avaliar CSRF de acordo com a estratégia de autenticação escolhida.

> OBS: implemente esta etapa depois de dominar os fluxos principais.
> A escolha entre sessão e tokens deve ser uma decisão explícita.

## 31. README e acompanhamento no GitHub

- [ ] Explicar o problema resolvido pela API.
- [ ] Informar o escopo atual.
- [ ] Listar as tecnologias utilizadas.
- [ ] Adicionar o diagrama de classes atualizado.
- [ ] Explicar a organização dos pacotes.
- [ ] Documentar as principais regras de negócio.
- [ ] Listar pré-requisitos para executar.
- [ ] Explicar como configurar o MySQL.
- [ ] Listar as variáveis de ambiente.
- [ ] Adicionar exemplos sem credenciais reais.
- [ ] Explicar como executar pelo Maven Wrapper.
- [ ] Explicar como executar os testes.
- [ ] Explicar como acessar a documentação da API.
- [ ] Adicionar um fluxo de uso completo.
- [ ] Criar issues para tarefas maiores.
- [ ] Criar milestones por etapa.
- [ ] Fazer commits pequenos e com objetivo claro.
- [ ] Atualizar o checklist conforme concluir tarefas.
- [ ] Documentar decisões de modelagem relevantes.
- [ ] Registrar limitações conhecidas.
- [ ] Manter o README alinhado ao que está implementado.

## 32. Automação e entrega

- [ ] Criar workflow no GitHub Actions.
- [ ] Configurar o JDK utilizado pelo projeto.
- [ ] Executar os testes em pushes e pull requests.
- [ ] Configurar o banco necessário para testes de integração.
- [ ] Garantir que o build não dependa do MySQL da sua máquina.
- [ ] Criar um Dockerfile, caso queira praticar Docker.
- [ ] Criar um Compose com aplicação e MySQL.
- [ ] Configurar persistência dos dados do MySQL com volume.
- [ ] Configurar credenciais por variáveis de ambiente.
- [ ] Testar a inicialização a partir de um clone limpo.
- [ ] Executar o build final.
- [ ] Revisar arquivos antes de publicar.
- [ ] Confirmar que nenhum segredo foi versionado.
- [ ] Criar uma tag quando a primeira versão estiver funcional.
- [ ] Escrever as notas da versão.

## 33. Cenário final de validação

- [ ] Cadastrar um cliente.
- [ ] Cadastrar dois barbeiros.
- [ ] Cadastrar corte de 30 minutos.
- [ ] Cadastrar barba de 20 minutos.
- [ ] Associar especialidades aos barbeiros.
- [ ] Cadastrar jornadas com intervalo de almoço.
- [ ] Agendar corte e barba às 09h.
- [ ] Confirmar que o atendimento termina às 09h50.
- [ ] Tentar agendar outro cliente às 09h30 com o mesmo barbeiro.
- [ ] Confirmar que a API rejeita o conflito.
- [ ] Agendar outro cliente às 09h50.
- [ ] Confirmar que a API aceita o horário adjacente.
- [ ] Alterar o preço e a duração do corte no cadastro.
- [ ] Confirmar que o primeiro agendamento preserva os valores contratados.
- [ ] Confirmar o agendamento.
- [ ] Iniciar o atendimento.
- [ ] Registrar o consumo de uma lâmina.
- [ ] Conferir a redução do estoque.
- [ ] Registrar pagamento parcial em dinheiro.
- [ ] Tentar concluir com saldo pendente.
- [ ] Confirmar que a API impede a conclusão.
- [ ] Registrar o restante em PIX.
- [ ] Concluir o atendimento.
- [ ] Conferir os pontos de fidelidade.
- [ ] Conferir a comissão do barbeiro.
- [ ] Tentar concluir novamente.
- [ ] Confirmar que não houve duplicação de pontos ou comissão.
- [ ] Consultar o histórico do cliente.
- [ ] Consultar o relatório do período.

## Ordem sugerida de implementação

- [ ] Etapa 1: projeto, MySQL e organização dos pacotes.
- [ ] Etapa 2: clientes, barbeiros e serviços.
- [ ] Etapa 3: especialidades e jornadas.
- [ ] Etapa 4: agendamentos e disponibilidade.
- [ ] Etapa 5: transições de status e reagendamento.
- [ ] Etapa 6: pagamentos.
- [ ] Etapa 7: estoque e consumo.
- [ ] Etapa 8: fidelidade, comissões e relatórios.
- [ ] Etapa 9: autenticação e autorização.
- [ ] Etapa 10: revisão, automação e primeira versão.

> OBS: escrever testes e documentação ao longo de cada etapa.