Aqui vai uma proposta de testes de integracao para o fluxo Cadastro de hospede → Criacao de reserva → Atualizacao de disponibilidade do quarto. Estou descrevendo em formato de cenarios com pre-condicoes, passos e verificacoes esperadas.

CTI-01 - Fluxo completo com sucesso

Pre-condicoes: Quarto 101 existente com status Livre.
Passos:
Cadastrar hospede valido.
Criar reserva para o hospede no quarto 101 (check-in/checkout validos).
Buscar o quarto 101.
Esperado:
Hospede persistido.
Reserva criada com status Ativa/Confirmada.
Status do quarto 101 atualizado para Ocupado.
CTI-02 - Falha ao criar reserva com quarto ocupado

Pre-condicoes: Quarto 101 com status Ocupado; hospede valido cadastrado.
Passos: tentar criar reserva no quarto 101.
Esperado:
Reserva nao criada.
Mensagem de erro de disponibilidade.
Status do quarto permanece Ocupado.
CTI-03 - Falha ao criar reserva com datas invalidas

Pre-condicoes: Quarto 101 livre; hospede valido cadastrado.
Passos: criar reserva com checkout <= checkin.
Esperado:
Reserva nao criada.
Erro de validacao de datas.
Status do quarto permanece Livre.
CTI-04 - Cancelamento de reserva libera quarto

Pre-condicoes: Reserva ativa para quarto 101.
Passos: cancelar reserva e consultar quarto.
Esperado:
Reserva com status Cancelada.
Quarto 101 retorna para Livre.
CTI-05 - Conclusao de reserva libera quarto

Pre-condicoes: Reserva ativa para quarto 101.
Passos: concluir reserva e consultar quarto.
Esperado:
Reserva com status Concluida.
Quarto 101 retorna para Livre.
Se quiser, eu transformo esses cenarios em testes automatizados (Spring + Testcontainers ou Node + in-memory) e já escrevo o esqueleto dos casos.

