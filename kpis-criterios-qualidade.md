KPIs do projeto

Operacao
- Disponibilidade do servico: >= 99% em horario comercial.
- Latencia p95 API: <= 500ms para operacoes CRUD principais.
- Taxa de erro 5xx: <= 1% por dia.
- Health check success rate: >= 99.5%.

Negocio
- Taxa de ocupacao: quartos ocupados / total de quartos, meta definida pelo hotel.
- Tempo medio para criar reserva: <= 2 min (fluxo recepcao).
- Taxa de cancelamento: <= 10% mensal (acompanhar tendencia).
- Tempo de atualizacao de status de quarto: <= 2 min apos acao da governanca.

Dados
- Conflitos de reserva (quarto duplicado no mesmo periodo): 0 por mes.
- Duplicidade de cadastro (CPF): 0 por mes.

Qualidade tecnica
- Cobertura de testes unitarios (dominio/servicos): >= 70%.
- Taxa de defeitos em producao: <= 2 por mes (severidade alta).
- Tempo medio de recuperacao (MTTR): <= 60 min.

Criterios de qualidade (mensuraveis)

Confiabilidade
- Operacoes criticas (criar reserva, atualizar status) devem ser transacionais.
- Nenhuma reserva deve ser criada para quarto ocupado no mesmo periodo.

Desempenho
- Respostas de listagem devem suportar paginacao.
- Consultas mais usadas devem possuir indices (quarto, status, datas).

Seguranca e LGPD
- CPF e email devem ser mascarados em logs.
- Acesso a dados deve respeitar perfis (recepcao, governanca, admin).

Manutenibilidade
- Lint ativo e sem erros no CI.
- Complexidade ciclica por metodo <= 10.
- Duplicacao de codigo <= 5% (metrica de analise estatica).

Testes
- Testes unitarios para regras de negocio e validacoes criticas.
- Testes de integracao para fluxo hospede -> reserva -> status do quarto.

Observabilidade
- Logs estruturados com request id, usuario e latencia.
- Alertas para p95 acima do limite e aumento de 5xx.

Criterios de aceitacao para entrega (Definition of Done)
- Funcionalidade implementada com testes unitarios.
- Documentacao atualizada (casos de uso e criterios de aceitacao).
- Logs e metricas adicionados para o fluxo.
- Revisao de codigo aprovada.
