Decisoes arquiteturais criticas

DA01 - Estilo arquitetural: monolito modular em camadas
Decisao: adotar monolito modular com camadas (apresentacao, aplicacao, dominio, infraestrutura).
Justificativa: reduz latencia interna, simplifica deploy e operacao para um unico hotel.
Consequencias: menor custo operacional; modularizacao permite extrair servicos no futuro.

DA02 - Persistencia: banco de dados relacional
Decisao: usar banco relacional para quartos, hospedes, reservas, usuarios e logs.
Justificativa: integridade referencial e consultas de relatorios de ocupacao.
Consequencias: precisa de migracoes e indices para desempenho.

DA03 - Regras de negocio no dominio
Decisao: centralizar validacoes (CPF, unicidade de numero do quarto) no dominio.
Justificativa: evita duplicacao e garante consistencia em toda a aplicacao.
Consequencias: requer testes de unidade para regras criticas.

DA04 - Controle de acesso por perfis
Decisao: perfis recepcao, governanca e admin para acesso a funcionalidades.
Justificativa: separa responsabilidades e reduz risco de operacao indevida.
Consequencias: exige gestao de usuarios e autorizacao por rota/caso de uso.

DA05 - Auditoria de alteracoes
Decisao: registrar logs de alteracao para quartos, hospedes e reservas.
Justificativa: rastreabilidade e suporte a conformidade com LGPD.
Consequencias: aumenta volume de dados e exige politica de retencao.

DA06 - UI web responsiva e componentes modernos
Decisao: interface web responsiva com componentes modernos e paleta verde/azul.
Justificativa: atende ao requisito visual e facilita uso em desktop e mobile.
Consequencias: demanda padronizacao visual e biblioteca de componentes.
