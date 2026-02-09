Achados (ordenados por severidade)

Baixa – excecoes genericas sem contexto padronizado: InMemoryQuartoRepository lança Error genérico. Em testes isso e ok, mas em ambientes reais fica dificil diferenciar “duplicado” vs “nao encontrado”. Sugestao: usar classes de erro especificas (ex: QuartoDuplicadoError, QuartoNaoEncontradoError) ou um enum de codigos. quartos.ts:39-62
Baixa – ausencia de protecao contra mutacao externa: listar() retorna a instancia de Quarto mantida no mapa. Quem consome pode mutar (ex: definirCamas) e afetar o repositorio sem passar por atualizar. Sugestao: retornar copias imutaveis ou clonar valores. quartos.ts:65-66
Baixa – acoplamento de regras de validacao ao repositorio: o repositorio conhece regras de negocio (“numero duplicado”, “nao encontrado”). Sugestao: mover essas validacoes para o service, mantendo o repositorio como simples armazenamento. quartos.ts:44-57
Refatoracoes sugeridas (objetivas)

Criar erros especificos e usa-los no QuartoService ou repositorio.
Em listar(), retornar copias (Array.from(...).map(quarto => this.clone(quarto))).
Centralizar validacao de duplicidade e existencia no service para manter o repositorio simples.
Se quiser, eu aplico essas refatoracoes no codigo.