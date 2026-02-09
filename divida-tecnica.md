Isso reduz divida tecnica porque melhora a previsibilidade e a manutencao do codigo sem mudar o comportamento:

Erros especificos deixam o fluxo de falhas mais claro e evitam catch generico espalhado, facilitando tratamento e testes.
Clonagem defensiva protege o estado interno do repositorio contra mutacoes acidentais, reduzindo bugs ocultos.
Separacao explicita de responsabilidades no repositorio melhora legibilidade e reduz acoplamento com regras de negocio.
Se quiser, posso documentar essa justificativa em um arquivo (ex: divida-tecnica.md).