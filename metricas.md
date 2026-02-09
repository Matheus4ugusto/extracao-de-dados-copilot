Metricas a monitorar

Disponibilidade: uptime por ambiente (SLA 99%), health check success rate, tempo de indisponibilidade.
Latencia: p50/p95/p99 por endpoint (ex: POST /hospedes, POST /reservas, GET /quartos), tempo de resposta do banco.
Erros: taxa de erro HTTP 4xx/5xx, erros por tipo (validacao, conflito, integridade), retries e timeouts.
Negocio: ocupacao (% quartos ocupados), reservas criadas/canceladas por dia, quartos em manutencao/limpeza.
Recursos: CPU, memoria, uso de disco, conexoes DB ativas, fila de conexoes.
SLA interno: tempo medio de cadastro de reserva, tempo para atualizar status do quarto.
Logs recomendados

Requisicoes: request id, endpoint, metodo, status HTTP, latencia, usuario/role.
Auditoria: quem criou/alterou quarto, hospede e reserva; antes/depois (dados sensiveis mascarados).
Erro e excecao: stack trace, codigo de erro, contexto (quarto/hospede/reserva).
Integridade: conflitos de numero de quarto, CPF duplicado, reserva com datas invalidas.
Se quiser, eu registro isso em um arquivo (ex: metricas-logs.md) e adiciono exemplos de payload de log.