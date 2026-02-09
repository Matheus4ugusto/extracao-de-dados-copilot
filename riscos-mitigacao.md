Riscos tecnicos + mitigacao

Concorrencia e disponibilidade de quarto: risco de duas reservas para o mesmo quarto. Mitigacao: lock otimista/pessimista, transacoes e validacao de status no momento da reserva.
Persistencia inconsistente (status vs reserva): risco de status divergente do quarto. Mitigacao: atualizar status em transacao unica e criar testes de integracao.
Performance do banco: crescimento de reservas pode degradar consultas. Mitigacao: indices (quarto, status, datas), paginacao e metricas de latencia.
Validacao de CPF simplificada: pode aceitar CPFs invalidos. Mitigacao: algoritmo completo de CPF e testes unitarios.
Logs e dados sensiveis: vazamento de CPF/email em logs. Mitigacao: mascarar dados, politicas LGPD e revisao de logs.
Riscos gerenciais + mitigacao

Escopo crescendo: novas regras sem replanejamento. Mitigacao: backlog priorizado e controle de mudancas por sprint.
Cronograma subestimado: atrasos por tarefas nao previstas. Mitigacao: buffer de sprint e revisao semanal de risco.
Dependencia de pessoa-chave: knowledge gap. Mitigacao: documentacao viva e revisao por pares.
Ambiente/infra instavel: testes bloqueados. Mitigacao: ambiente local padronizado (Docker) e pipeline CI com checks basicos.
Se quiser, eu registro em um arquivo (ex: riscos-mitigacao.md).