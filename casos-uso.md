Casos de uso principais

UC01 - Cadastrar quarto
Atores: Recepcionista
Pre-condicoes: Usuario autenticado com permissao de gestao de quartos.
Pos-condicoes: Quarto cadastrado e disponivel na lista de quartos.

UC02 - Editar quarto
Atores: Recepcionista
Pre-condicoes: Quarto cadastrado; usuario autenticado com permissao.
Pos-condicoes: Dados do quarto atualizados na lista.

UC03 - Listar quartos e disponibilidade
Atores: Governanca, Recepcionista
Pre-condicoes: Usuario autenticado.
Pos-condicoes: Lista de quartos exibida com status atualizado.

UC04 - Atualizar status do quarto
Atores: Governanca
Pre-condicoes: Quarto cadastrado; usuario autenticado com permissao.
Pos-condicoes: Status do quarto alterado para Livre, Ocupado, Manutencao ou Limpeza.

UC05 - Cadastrar hospede
Atores: Recepcionista
Pre-condicoes: Usuario autenticado com permissao de gestao de hospedes.
Pos-condicoes: Hospede cadastrado e visivel na lista.

UC06 - Editar hospede
Atores: Recepcionista
Pre-condicoes: Hospede cadastrado; usuario autenticado com permissao.
Pos-condicoes: Dados do hospede atualizados na lista.

UC07 - Listar hospedes
Atores: Recepcionista
Pre-condicoes: Usuario autenticado.
Pos-condicoes: Lista de hospedes exibida com nome, sobrenome e CPF.

UC08 - Criar reserva
Atores: Recepcionista
Pre-condicoes: Hospede e quarto cadastrados; quarto disponivel; usuario autenticado com permissao.
Pos-condicoes: Reserva criada e exibida na lista; status do quarto refletido como ocupado.

UC09 - Editar reserva
Atores: Recepcionista
Pre-condicoes: Reserva existente; usuario autenticado com permissao.
Pos-condicoes: Reserva atualizada e exibida na lista.

UC10 - Listar reservas
Atores: Recepcionista
Pre-condicoes: Usuario autenticado.
Pos-condicoes: Lista de reservas exibida com quarto, tipo, hospede e status.

UC11 - Validar numero de quarto
Atores: Sistema
Pre-condicoes: Usuario informa numero de quarto.
Pos-condicoes: Numero aprovado se unico; erro apresentado se duplicado.

UC12 - Validar CPF
Atores: Sistema
Pre-condicoes: Usuario informa CPF ao cadastrar ou editar hospede.
Pos-condicoes: CPF aprovado se valido e unico; erro apresentado caso contrario.
