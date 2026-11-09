# Trabalho neste repositório

Leia README.md, docs/architecture.md e docs/backlog.md antes de alterar o projeto.
Use [.agents/skills/ciclo-desenvolvimento/SKILL.md](.agents/skills/ciclo-desenvolvimento/SKILL.md)
para exploração, planejamento, implementação e revisão. Ferramentas sem descoberta
automática de skills devem ler esse arquivo explicitamente.

## Contexto e decisões
- Java 21, Spring Boot, Maven, PostgreSQL; módulo em system.springboot.
- Desenvolvimento com Compose Watch; configuração via ambiente. Sem CI nesta etapa.
- Não há consumidores ou dados históricos a preservar. Não apagar dados locais sem instrução.
- Permissões e regras de agendamento aguardam revisão de negócio. Consulte docs/api.md.
- Não inventar regras de negócio nem converter riscos estáticos em defeitos comprovados.

## Código
- Controllers: HTTP, validação de entrada e DTOs. Services: coordenação e transações.
- Repositories: persistência. Mappers: transformação explícita entre DTO e domínio.
- Injeção por construtor; manter o estilo do arquivo, quatro espaços em Java.
- Preferir mudanças pequenas, sem reformatar arquivos alheios à tarefa.
- Respostas HTTP devem evitar entidades, senhas e grafos bidirecionais.
- Não versionar segredos; exemplos devem indicar como obter valores locais.
- Comentários explicam motivos, restrições e invariantes essenciais. Evitar narrar
  operações, Javadoc óbvio e código comentado. Explicações extensas ficam em docs/conversa.

## Validação e aprendizado
- Testar comportamento e regressões relevantes, especialmente HTTP e segurança.
- Não desabilitar filtros para alegar validação da segurança.
- Comandos: veja README; Maven local exige JDK 21. Testes devem usar perfil test.
- Explicar conceitos, decisões, comandos e evidências para um desenvolvedor júnior.
- Mostrar como diagnosticar e verificar a solução; definir termos técnicos quando usados.
- Relatar testes executados, limitações, pendências e arquivos importantes.
- Registrar processos, sessões e containers iniciados para a implementação.
- Após a validação e o aceite do usuário, encerrar apenas os recursos iniciados para
  a tarefa; se o usuário pedir encerramento antes, essa instrução já autoriza fazê-lo.
- Confirmar que foram encerrados. Preservar volumes, dados e configuração local,
  salvo pedido explícito para removê-los. Não atingir processos preexistentes ou alheios.
- Enquanto o usuário ainda estiver validando a aplicação em execução, manter o
  ambiente disponível e informar claramente o que continua ativo.
