# Hotel Reservation Refactored

Refatoração completa de um **Sistema de Reserva de Hotel** em Java. O objetivo foi blindar o software contra conflitos de agendamento e melhorar a legibilidade do código através da correta tipagem de quartos e status.

## 🚀 Melhorias Aplicadas

* **Tratamento de Exceções (`try-catch`):** Captura de erros de input de dados, checagem de períodos de estadia inválidos (check-in posterior ao check-out) e indisponibilidade de quartos.
* **Uso de `Enums`:** Organização dos tipos de quarto (ex: `STANDARD`, `MASTER`, `DELUXE`) e estados da reserva (ex: `SOLICITADA`, `CHECK_IN`, `CHECK_OUT`, `NO_SHOW`).

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java
* **Paradigma:** Orientação a Objetos (POO)

---
*Garantindo reservas seguras através de código limpo e tratamento de erros preventivo.*
