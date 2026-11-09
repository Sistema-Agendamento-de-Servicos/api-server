# Validação da fundação

Executada em 08/11/2026 (America/Manaus), usando Docker, Java 21 e Maven 3.9.9.

## Testes automatizados

Comando: `docker compose --env-file .env.dev run --build --rm test`.
Resultado final: **19 testes, zero falhas, zero erros, zero ignorados**.

| Classe | Casos | Objetivo |
| --- | --- | --- |
| ApplicationTests | 1 | carregamento do contexto com perfil test |
| HttpSecurityTests | 7 | token ausente, malformado, esquema incorreto, expirado, usuário inexistente, válido e validação da rota pública |
| JwtTokenTests | 3 | subject, expiração e rejeição de segredo curto |
| SchedulingHttpTests | 5 | filtro separado de ID, DELETE, JSON de status, campos obrigatórios e ID inválido |
| SchedulingPersistenceTests | 2 | atualização JPQL/enum e ausência de registro |
| ResponseSerializationTests | 1 | resposta de usuário sem senha e relacionamentos |

O serviço test não recebe credenciais do banco dev. O log confirmou conexão H2 em
memória. VALUE e YEAR são configurados como identificadores no H2 para acomodar o
esquema existente; erros na criação do esquema interrompem a inicialização.
Os testes isolados de controller não alegam verificar autorização. Os testes de
segurança executam a cadeia real de filtros. A política de papéis ainda não foi aprovada.

## Verificações em desenvolvimento

- Imagem de desenvolvimento construída; API iniciou com PostgreSQL 17.7.
- Compose Watch aplicado a uma classe temporária com resposta HTTP observável:
  criação, edição, renomeação e exclusão refletidas na API.
- Erro de sintaxe intencional não publicou classes quebradas; a resposta anterior
  permaneceu disponível. Salvar a correção recompilou e atualizou a resposta.
- Classes temporárias removidas após a verificação.
- Alteração do POM disparou reconstrução/recriação do serviço.
- Registro em tabela temporária persistiu após reiniciar API e banco; tabela removida.
- Skill passou no quick_validate.py do skill-creator.
- `git diff --check` sem problemas; `.env.dev` confirmado ignorado pelo Git.

## Ajustes feitos após falhas

- Nome da propriedade Maven alterado para dev.build.directory para evitar referência
  circular com a propriedade interna build.directory.
- Serviço test separado do serviço api para não herdar o banco de desenvolvimento.
- Compatibilidade H2 com nomes existentes e criação estrita do esquema.
- Fixtures de persistência preencheram os campos obrigatórios do esquema.
- Fixture de paginação passou a usar página com Pageable definido, como no controller real.

## Limites e continuação

Não foi comprovado um fluxo completo de criação de agendamento: DTOs, relacionamentos,
capacidade e transições ainda precisam de revisão de negócio. A consulta de atualização
foi testada em H2; PostgreSQL foi verificado quanto à inicialização e persistência do
volume, não quanto a todas as operações. Políticas de propriedade, cadastro com roles,
cascatas e outras pendências estão em backlog.md e api.md.

Não há CI. O formatador automático e Swagger continuam pendentes de escolha. A
validação da skill verifica sua estrutura; a eficácia pedagógica será ajustada com uso.

## Encerramento após validação

A pedido do usuário, os serviços API e PostgreSQL foram encerrados com
`docker compose --env-file .env.dev down --volumes`. Os volumes de dados do banco e
cache Maven foram removidos. A consulta final não encontrou containers nem volumes
com o rótulo deste projeto. O arquivo `.env.dev` é configuração local, segue ignorado
pelo Git e pode ser reutilizado em uma próxima inicialização.
