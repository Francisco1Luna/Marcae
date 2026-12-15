# Marcaê

Sistema backend para gestão de aulas particulares individuais, controle de agendamentos e acompanhamento de cobranças via Pix.

## Sobre o Projeto

O **Marcaê** nasceu de uma necessidade real: organizar o fluxo completo de aulas particulares — desde o cadastro de alunos e definição do valor/hora do professor até o agendamento da aula, cálculo automático de valores por duração e controle do ciclo de vida do pagamento Pix (geração de código copia e cola, expiração e confirmação).

O projeto está sendo desenvolvido com foco em boas práticas de **Programação Orientada a Objetos (POO)**, modelagem de domínio e integridade relacional em banco de dados.

---

## Modelagem e Arquitetura (UML)

Abaixo está o diagrama de classes que orienta as entidades, regras de negócio e relacionamentos do MVP:

![Diagrama de Classes UML](docs/UML MVP.png)

### Decisões de Modelagem
* **Separação de estados:** O ciclo de vida da aula (`StatusAula`) e o ciclo de vida financeiro (`StatusPagamento`) são controlados por enums independentes, permitindo que uma aula aguarde pagamento enquanto a cobrança Pix possui seu próprio prazo de expiração.
* **Cálculo encapsulado:** A própria entidade `Aula` calcula seu valor total com base na `duracaoHoras` e no `valorHora` vigente do `Professor`, utilizando `BigDecimal` para precisão monetária.
* **Relacionamentos 1:N e 1:0..1:** Cada aula está vinculada a 1 professor e 1 aluno, e pode possuir no máximo 1 registro de pagamento ativo associado.

---

## Tecnologias e Ferramentas

* **Linguagem:** Java
* **Banco de Dados:** MySQL
* **Modelagem e Ferramentas:** UML (Draw.io), DBeaver, IntelliJ IDEA, Git & GitHub

---

## Estrutura do Repositório

```text
marcae/
├── database/
│   └── schema.sql          # Script DDL de criação das tabelas e constraints no MySQL
├── docs/
│   └── diagrama-classes.png # Diagrama de classes UML do MVP
└── src/                    # Código-fonte da aplicação em Java