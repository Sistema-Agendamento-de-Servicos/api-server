# Pendências

A autorização foi explicitamente adiada pelo usuário: mapear agora, definir na
revisão de negócio. Cada item deverá ganhar alternativas, decisão e testes antes
de implementação. Prioridade indica impacto, não autorização para ampliar escopo.

| Prioridade | Evidência | Decisão / critério de aceite |
| --- | --- | --- |
| Alta | cadastro aceita roles do cliente | definir atribuição de papel e criação de administrador; impedir elevação indevida |
| Alta | matchers exatos sobrepostos; anotações inativas | aprovar matriz por método, papel e proprietário; testar permitido/negado |
| Alta | SchedulingPostDto não transporta serviços/usuário e mapper não resolve veículo | definir criação de agendamento e vínculos; persistir um caso completo |
| Alta | cascatas ALL em serviços/agendamentos/usuário | definir efeitos de exclusão; testar preservação dos recursos compartilhados |
| Alta | UserService.replace recria entidade sem senha/roles | definir atualização parcial; preservar campos não editáveis |
| Média | unicidade usa telefone AND email | definir normalização; verificar cada duplicidade e atualizações do próprio registro |
| Média | limite de agendamento permite inserção com quatro existentes | definir capacidade, duração e concorrência; testar disputas simultâneas |
| Média | status alterável sem validar transições | definir transições permitidas e seus autores |
| Média | valueBasic não corresponde a value; DTO de serviço sem duração | revisar contrato, tipos monetários e duração |
| Média | ddl-auto=update em dev | escolher migrations antes de dados duráveis; testar criação de banco vazio |
| Média | overrides de Spring Security e compiler no POM | avaliar compatibilidade/dependências em tarefa própria |
| Baixa | português/inglês, nomes e arquivos IDE versionados | padronizar gradualmente após critérios acordados |
| Baixa | sem Swagger e formatador automático | comparar três alternativas e adotar em tarefa delimitada |

Formato dos próximos achados: evidência → impacto → alternativas → decisão → critério
de aceite → verificação. Correções fora da entrega atual não entram automaticamente.
