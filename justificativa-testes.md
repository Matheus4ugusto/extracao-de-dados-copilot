A estrategia de cobertura de testes foi pensada em camadas, cobrindo regras de negocio e fluxo ponta a ponta:

Unitarios (regra e validacao): Quarto e QuartoService sao testados com repositorio em memoria para garantir validacoes, cadastro e edicao sem dependencia externa. Isso esta em quartos.test.ts.
Integracao (fluxo de negocio): cenarios que conectam cadastro de hospede, criacao de reserva e atualizacao de disponibilidade do quarto, validando efeitos colaterais e consistencia do estado. Isso esta documentado em testes-integracao.md.
Cobertura por risco: foco em pontos criticos (unicidade de quarto, datas de reserva, atualizacao de status), que geram maior impacto no negocio.
Separacao por responsabilidade: unitarios garantem regras isoladas; integracao garante orquestracao entre modulos.
Se quiser, posso converter os cenarios de integracao em testes automatizados e incluir uma matriz de cobertura por requisito.

