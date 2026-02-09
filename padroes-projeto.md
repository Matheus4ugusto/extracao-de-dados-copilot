Padroes de projeto sugeridos

Repository: isola acesso a dados de Quarto, Hospede e Reserva, facilitando testes e troca de banco.
Service/Use Case (Application Service): organiza regras de negocio por caso de uso (criar reserva, atualizar status) e evita logica espalhada na UI.
DTO + Mapper: separa modelos de dominio da camada de apresentacao, reduz acoplamento e controla o que vai para a UI/API.
Factory: cria entidades (Reserva, Quarto) com validacoes obrigatorias, garantindo consistencia no dominio.
Strategy: encapsula regras variaveis, como calculo de preco por diaria ou politica de cancelamento (futuro).
Observer (Pub/Sub): notifica mudancas de status de quarto para telas ou logs sem acoplamento direto.
Se quiser, posso mapear cada padrao para classes concretas e ajustar ao stack que voce pretende usar.