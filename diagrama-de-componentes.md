Aqui esta um diagrama de componentes em Mermaid:

flowchart LR
  subgraph UI[Web UI]
    UIQuartos[Gestao de Quartos]
    UIHospedes[Gestao de Hospedes]
    UIReservas[Gestao de Reservas]
    UIAuth[Autenticacao e Perfis]
  end

  subgraph APP[Aplicacao]
    CQQuartos[Casos de Uso: Quartos]
    CQHospedes[Casos de Uso: Hospedes]
    CQReservas[Casos de Uso: Reservas]
    CQAUD[Auditoria]
  end

  subgraph DOM[Dominio]
    DQuarto[Entidade Quarto]
    DHospede[Entidade Hospede]
    DReserva[Entidade Reserva]
    DRegras[Regras e Validacoes]
  end

  subgraph INF[Infraestrutura]
    RepoQuartos[Repositorio de Quartos]
    RepoHospedes[Repositorio de Hospedes]
    RepoReservas[Repositorio de Reservas]
    RepoLogs[Repositorio de Logs]
    DB[(Banco de Dados Relacional)]
  end

  UIQuartos --> CQQuartos
  UIHospedes --> CQHospedes
  UIReservas --> CQReservas
  UIAuth --> CQQuartos
  UIAuth --> CQHospedes
  UIAuth --> CQReservas

  CQQuartos --> DQuarto
  CQQuartos --> DRegras
  CQHospedes --> DHospede
  CQHospedes --> DRegras
  CQReservas --> DReserva
  CQReservas --> DRegras
  CQAUD --> DRegras

  CQQuartos --> RepoQuartos
  CQHospedes --> RepoHospedes
  CQReservas --> RepoReservas
  CQAUD --> RepoLogs

  RepoQuartos --> DB
  RepoHospedes --> DB
  RepoReservas --> DB
  RepoLogs --> DB

Se preferir em UML (PlantUML), posso gerar tambem.