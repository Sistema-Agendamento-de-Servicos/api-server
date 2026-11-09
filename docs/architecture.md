# Arquitetura e decisões

Monólito Spring MVC com Java 21, Maven Wrapper 3.9.9, JPA, PostgreSQL, JWT e MapStruct.
O fluxo principal é controller → service → repository. DTOs de resposta contêm
campos escalares para evitar expor credenciais e percorrer grafos JPA bidirecionais.

## Ambiente

Docker Compose reúne API e PostgreSQL. Cache Maven e dados do banco usam volumes
nomeados. A API usa Java no container; o host precisa somente de Docker/Compose.
O perfil test usa H2 isolado e não prova comportamento específico de PostgreSQL.

Compose Watch sincroniza fontes e chama scripts/dev-recompile.sh. `flock` serializa
compilações: duas gravações não publicam classes simultaneamente. Maven compila em
/tmp/api-compile; rsync publica classes e remove classes antigas após exclusões.
O arquivo `.reloadtrigger` é atualizado por último para DevTools só reiniciar após
publicação bem-sucedida. A compilação inicial ocorre em scripts/dev-start.sh.

O parâmetro Maven `dev.build.directory` permite um diretório temporário sem alterar o
local das classes usadas pela aplicação. Mudanças no POM reconstruem o container,
pois dependências carregadas pela JVM precisam ser atualizadas.

## Alternativas debatidas

| Objetivo | Alternativas | Escolha |
| --- | --- | --- |
| Ambiente | banco em Docker; aplicação+banco; Dev Container | aplicação+banco |
| Configuração | ambiente; arquivo externo; serviço de segredos | ambiente |
| Atualização | Watch+compilação; volume+observador; rebuild a cada edição | Watch+compilação |
| Harness | instruções; scripts+CI; skill de ciclo | instruções+skill, sem CI |
| API | corrigir atual; contrato primeiro; nova versão | corrigir atual |
| Segurança | inventário; testes HTTP; cenários completos | inventário agora; negócio depois |
| Banco | leitura; comparação com existente; banco descartável | leitura e descartável |
| Testes | unitários de negócio; HTTP; integração ampla | HTTP prioritariamente |

Não há dados históricos ou consumidores. Não foi aprovada uma nova política de
papéis/propriedade. A matriz documenta o estado observado, não uma política ideal.
Formatação: preservar quatro espaços e o estilo local; a escolha de formatador
continua pendente (Maven, convenções manuais ou IDE), sem adoção silenciosa.
