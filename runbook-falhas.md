Runbook de resposta a falhas

Objetivo
Restaurar servico e minimizar impacto em casos de indisponibilidade, lentidao ou erros elevados.

Indicadores de alerta
- Uptime abaixo do SLA ou health check falhando.
- p95/p99 de latencia acima do limite definido.
- Taxa de erro 5xx acima do limite.
- Falhas em reservas ou atualizacao de status de quartos.

Fluxo de resposta (alto nivel)
1) Identificar impacto (usuarios/funcionalidades afetadas).
2) Mitigar rapidamente (rollback, escala, desativar funcionalidade).
3) Diagnosticar causa raiz (logs, metricas, rastreamento).
4) Corrigir e validar (hotfix, config, dados).
5) Comunicar e registrar (post-mortem, acoes preventivas).

Procedimentos por tipo de falha

1) Indisponibilidade total
- Verificar health checks e status do deploy.
- Executar rollback para a ultima versao estavel.
- Verificar logs de inicializacao e conexao com o banco.
- Confirmar retorno da saude e monitorar por 30 minutos.

2) Latencia elevada
- Verificar uso de CPU/memoria e conexoes do banco.
- Aumentar replicas do servico (scale out).
- Identificar endpoints mais lentos e logs de consultas.
- Aplicar cache temporario se necessario.

3) Erros 5xx em alta
- Correlacionar erros com deploy recente.
- Identificar stack trace recorrente nos logs.
- Rollback ou hotfix com validacao rapida.
- Confirmar reducao de erros apos correcoes.

4) Falha em criacao de reserva
- Verificar disponibilidade do quarto e conflitos de status.
- Validar integridade das tabelas de reservas/quartos.
- Reprocessar reservas afetadas (se aplicavel).
- Notificar equipe de recepcao se houver impacto em check-ins.

5) Falha em atualizacao de status do quarto
- Confirmar permissao e regra de negocio.
- Verificar logs de auditoria e transacoes.
- Ajustar dados inconsistentes ou corrigir regra.

Checklists rapidos

Mitigacao rapida
- Rollback disponivel?
- Escalabilidade ativada?
- Feature flag para desativar funcionalidade critica?

Diagnostico
- Logs do servico
- Metricas de latencia/erros
- Estado do banco (conexoes, locks)

Pos-falha
- Registrar incidente
- Abrir tarefa de causa raiz
- Atualizar runbook se necessario

Contatos e comunicacao
- Acionar responsavel de plantao.
- Comunicar status ao time de operacao/negocio.
- Atualizar canal de incidentes a cada 30 minutos.
