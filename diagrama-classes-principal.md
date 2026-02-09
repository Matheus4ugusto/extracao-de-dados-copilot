classDiagram
  class Quarto {
    +int numero
    +int capacidade
    +string tipo
    +decimal precoDiaria
    +bool temFrigobar
    +bool temCafeManha
    +bool temArCondicionado
    +bool temTV
    +string statusDisponibilidade
  }

  class Cama {
    +string tipo
    +int quantidade
  }

  class Hospede {
    +string nome
    +string sobrenome
    +string cpf
    +string email
  }

  class Reserva {
    +string codigo
    +date dataCheckin
    +date dataCheckout
    +string status
  }

  Quarto "1" --> "0..*" Cama : possui
  Reserva "1" --> "1" Quarto : reserva
  Reserva "1" --> "1" Hospede : hospeda