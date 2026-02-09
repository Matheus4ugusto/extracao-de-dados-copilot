Historias de usuario

Gestao de quartos
- Como recepcionista, eu quero cadastrar quarto com numero, capacidade, tipo, preco e facilidades, para que o inventario fique completo.
	Criterios de aceitacao (Given-When-Then):
	Given que estou no cadastro de quarto e preenchi os campos obrigatorios
	When eu salvo o quarto
	Then o quarto e criado e aparece na lista de quartos
- Como recepcionista, eu quero editar dados de um quarto, para que eu corrija informacoes quando necessario.
	Criterios de aceitacao (Given-When-Then):
	Given que existe um quarto cadastrado
	When eu edito os dados e salvo
	Then as alteracoes ficam visiveis na lista de quartos
- Como governanca, eu quero listar quartos com disponibilidade, para que eu organize limpeza e manutencao.
	Criterios de aceitacao (Given-When-Then):
	Given que existem quartos cadastrados com status diferentes
	When eu acesso a lista de quartos
	Then eu vejo cada quarto com seu status de disponibilidade
- Como governanca, eu quero alterar o status do quarto para Livre, Ocupado, Manutencao ou Limpeza, para que a equipe saiba o estado real.
	Criterios de aceitacao (Given-When-Then):
	Given que estou na lista de quartos
	When eu seleciono um novo status para um quarto
	Then o status e atualizado e exibido na lista
- Como recepcionista, eu quero definir tipos e quantidades de cama, para que a acomodacao atenda o hospede.
	Criterios de aceitacao (Given-When-Then):
	Given que estou cadastrando ou editando um quarto
	When eu seleciono o tipo de cama e informo a quantidade
	Then as camas ficam registradas no quarto

Gestao de hospedes
- Como recepcionista, eu quero cadastrar hospede com nome, sobrenome, CPF e email, para que eu identifique e contate o cliente.
	Criterios de aceitacao (Given-When-Then):
	Given que estou no cadastro de hospede e preenchi os campos obrigatorios
	When eu salvo o hospede
	Then o hospede e criado e aparece na lista de hospedes
- Como recepcionista, eu quero editar dados de hospede, para que eu mantenha o cadastro atualizado.
	Criterios de aceitacao (Given-When-Then):
	Given que existe um hospede cadastrado
	When eu edito os dados e salvo
	Then as alteracoes ficam visiveis na lista de hospedes
- Como recepcionista, eu quero listar hospedes por nome e CPF, para que eu localize rapidamente.
	Criterios de aceitacao (Given-When-Then):
	Given que existem hospedes cadastrados
	When eu acesso a lista de hospedes
	Then eu vejo nome, sobrenome e CPF de cada hospede

Gestao de reservas
- Como recepcionista, eu quero criar reserva vinculando hospede a um quarto, para que eu garanta a hospedagem.
	Criterios de aceitacao (Given-When-Then):
	Given que existe um hospede e um quarto disponivel
	When eu crio a reserva vinculando ambos
	Then a reserva e registrada e aparece na lista de reservas
- Como recepcionista, eu quero editar uma reserva, para que eu ajuste datas ou acomodacoes.
	Criterios de aceitacao (Given-When-Then):
	Given que existe uma reserva cadastrada
	When eu altero os dados e salvo
	Then a reserva atualizada aparece na lista de reservas
- Como recepcionista, eu quero listar reservas com quarto, tipo, hospede e status, para que eu acompanhe check-ins e ocupacao.
	Criterios de aceitacao (Given-When-Then):
	Given que existem reservas cadastradas
	When eu acesso a lista de reservas
	Then eu vejo numero do quarto, tipo, hospede e status

Validacoes
- Como administrador, eu quero garantir unicidade do numero do quarto, para que nao haja conflitos no inventario.
	Criterios de aceitacao (Given-When-Then):
	Given que ja existe um quarto com o mesmo numero
	When eu tento cadastrar outro quarto com esse numero
	Then o sistema impede o cadastro e informa o erro
- Como administrador, eu quero validar formato e unicidade do CPF, para que o cadastro seja confiavel.
	Criterios de aceitacao (Given-When-Then):
	Given que informo um CPF invalido ou ja cadastrado
	When eu tento salvar o hospede
	Then o sistema bloqueia o salvamento e exibe a mensagem de validacao
