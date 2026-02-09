Para este escopo (um unico hotel), eu sugiro monolito modular em camadas. E simples de operar, reduz custo e ainda permite evolucao para servicos no futuro.

Arquitetura proposta

Camada de Apresentacao (Web UI): telas de quartos, hospedes e reservas.
Camada de Aplicacao (Casos de Uso): orquestra regras (criar reserva, atualizar status).
Camada de Dominio (Entidades e Regras): Quarto, Hospede, Reserva, validacoes (CPF, unicidade).
Camada de Infraestrutura: persistencia em banco relacional, logs, integracoes futuras.
Modulos internos (no monolito)

Quartos: cadastro, listagem, status, camas.
Hospedes: cadastro, listagem, validacoes.
Reservas: criacao, edicao, lista e vinculos.
Autenticacao/Perfis: recepcao, governanca, admin.
Auditoria: historico de alteracoes.
Banco de dados (relacional)

Tabelas: quartos, camas, hospedes, reservas, usuarios, logs.
Se preferir, posso descrever uma versao microservicos (com reservas separado), mas para um unico hotel o monolito modular tende a ser o melhor custo-beneficio