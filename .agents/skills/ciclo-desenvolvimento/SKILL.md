---
name: ciclo-desenvolvimento
description: Conduzir exploração, debate, planejamento, implementação e revisão nesta API, com aprendizado guiado e alternativas técnicas. Usar em mudanças do projeto; respeitar solicitações limitadas a diagnóstico ou plano.
---

# Ciclo de desenvolvimento

1. Explorar o código e as evidências. Distinguir fatos, hipóteses e decisões de negócio.
2. Apresentar pelo menos três alternativas para decisões relevantes, com funcionamento,
   esforço, riscos e recomendação. Explicar quando houver menos de três caminhos viáveis.
   Ajustes mecânicos seguem decisões existentes sem reabrir o debate.
3. Debater dúvidas e elaborar plano com escopo, arquivos afetados e critérios de aceite.
   Respeitar a etapa solicitada. Uma aprovação existente autoriza executar o plano;
   não pedir novamente aprovação para as ações já cobertas.
4. Implementar mudanças delimitadas e explicar as decisões técnicas importantes.
5. Revisar e executar verificações relevantes; informar o que cada uma comprova e limita.
6. Mapear erros e melhorias somente da implementação, com evidência, impacto e aceite.
   Descobertas fora do escopo vão para o backlog.
7. Replanejar os ajustes, implementar e retestar inclusive regressões relacionadas.
8. Encerrar quando critérios estiverem atendidos, verificações passarem e não houver
   bloqueante conhecido. Pendências externas e melhorias opcionais ficam explícitas.
   Não usar número de achados como único indicador nem repetir testes sem motivo.
9. Controlar o ciclo de vida dos recursos iniciados para a tarefa. Identificar
   processos, sessões e containers antes de encerrar. Após a validação e o aceite
   do usuário, parar apenas os recursos criados na implementação e confirmar o
   resultado. Um pedido explícito de encerramento autoriza fazer isso antes.
   Enquanto o usuário valida o ambiente, mantê-lo disponível e informar seu estado.
   Preservar volumes, dados e configuração local, salvo instrução explícita.

## Aprendizado guiado

O usuário é desenvolvedor júnior e deseja autonomia. Durante cada etapa:
- Explique como e por que a solução funciona usando exemplos reais do projeto.
- Defina termos técnicos e explique comandos com efeitos relevantes.
- Mostre como reproduzir achados, interpretar erros e verificar correções.
- Explique alternativas e custos sem ocultar detalhes técnicos úteis.
- Ofereça pequenos experimentos opcionais; não condicione o progresso a exercícios.
- Na entrega, indique como operar, diagnosticar e modificar a implementação.

Mantenha comentários de código essenciais conforme AGENTS.md. Documentação e conversa
são os lugares para explicações detalhadas. Preserve decisões e autorização entre rodadas.
