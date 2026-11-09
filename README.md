# API de agendamento automotivo

API Java 21 / Spring Boot 3.3.5 para usuários, veículos, serviços e agendamentos.
Código em `system.springboot`, persistência JPA em PostgreSQL, autenticação JWT e
mapeamento de objetos com MapStruct. O projeto está em revisão técnica e de negócio.
As permissões atuais e limitações estão em [docs/api.md](docs/api.md).

## Desenvolvimento com Docker

Requisitos: Docker Engine ativo, Docker Compose **2.32.2 ou superior** (suporte a
`sync+exec`), portas locais 8080 e 5432 livres. Não é necessário Java no host.

```sh
cp .env.dev.example .env.dev
openssl rand -hex 32
```

Copie o resultado do segundo comando para `JWT_SECRET` em `.env.dev`. O valor deve
ter pelo menos 32 caracteres. Esse arquivo é local e ignorado pelo Git. A senha
exemplo do banco serve apenas para desenvolvimento. Ajuste APP_PORT e DB_PORT se
as portas estiverem ocupadas. O Compose lê o arquivo explicitamente; Spring recebe
as variáveis do container, não carrega `.env.dev` sozinho.

```sh
docker compose --env-file .env.dev up --build --watch
```

A primeira execução baixa imagens e dependências Maven. Aguarde o log `Started
Application`. A API escuta em `http://localhost:8080`, vinculada apenas ao host local.
O banco usa um volume persistente e a API aguarda seu healthcheck.

Ao salvar Java ou recursos, Compose sincroniza os arquivos e executa a compilação.
As classes são compiladas separadamente, publicadas somente após sucesso e DevTools
reinicia a aplicação. Erros ficam nos logs; salve a correção para tentar novamente.
Mudanças no POM, Dockerfile ou scripts reconstruem o serviço. Testes são sincronizados,
mas executados explicitamente. Variáveis de ambiente exigem recriação:

```sh
docker compose --env-file .env.dev up -d --force-recreate api
docker compose --env-file .env.dev logs -f api
```

Retome `up --watch` para continuar acompanhando arquivos. Ctrl+C encerra a sessão
em primeiro plano. Para encerrar os serviços mantendo os dados:

```sh
docker compose --env-file .env.dev down
```

**Apaga os dados locais:** apenas quando quiser recomeçar o banco e o cache Maven:

```sh
docker compose --env-file .env.dev down --volumes
```

## Testes

Teste em container separado, com os fontes atuais da imagem:

```sh
docker compose --env-file .env.dev run --build --rm test
```

O perfil `test` usa H2 em memória e uma chave exclusiva de testes. Não acessa o banco
de desenvolvimento. Testes HTTP de segurança incluem a cadeia real de filtros;
testes isolados de controller validam apenas contrato, não autorização. H2 não
comprova compatibilidade com PostgreSQL: a inicialização em PostgreSQL é verificada
separadamente. Resultados da entrega: [docs/validation.md](docs/validation.md).

Alternativa local, com JDK 21:

```sh
cd system.springboot
sh mvnw test
```

## Estrutura e aprendizado

- `controller`: recebe HTTP e devolve DTOs.
- `service`: coordena operações e transações.
- `repository` e `domain`: consultas e entidades persistidas.
- `dto` e `mapper`: contratos e transformações.
- `security` e `middlewares`: autenticação e autorização.
- [Arquitetura e ambiente](docs/architecture.md).
- [Rotas e permissões observadas](docs/api.md).
- [Pendências de negócio e técnicas](docs/backlog.md).
- [Instruções para IA](AGENTS.md) e [skill de desenvolvimento](.agents/skills/ciclo-desenvolvimento/SKILL.md).

Experimento: altere uma mensagem de validação, salve e observe sincronização,
compilação e reinício nos logs. Depois envie a mesma entrada inválida e compare a
resposta. Compilar valida tipos; testar verifica comportamento; reiniciar carrega
as classes novas. Esses passos têm responsabilidades diferentes.

## Diagnóstico rápido

- `JWT_SECRET` ausente: configure `.env.dev`; o Compose interrompe antes de iniciar.
- Docker sem acesso: verifique instalação, daemon e permissões do usuário.
- Porta ocupada: ajuste APP_PORT/DB_PORT e recrie os serviços.
- Código não atualiza: confirme `--watch`, versão do Compose e erros de compilação.
- 401: token ausente/inválido/expirado ou usuário inexistente.
- 403 em uma rota com token válido: consulte a matriz; várias permissões ainda
  precisam de revisão de negócio.

Sem CI, Swagger ou migrations nesta entrega. O Hibernate atualiza o esquema apenas
no perfil dev; migrations devem ser decididas antes de um ambiente com dados duráveis.
