# 🏦 FIAP Bank ATM - Versão Beta (Checkpoint 2)

Este projeto é um simulador de Caixa Eletrônico (ATM) operando em console, desenvolvido como parte da avaliação "Checkpoint 2" do curso de Engenharia de Software da FIAP. 

A "Versão Beta" representa uma refatoração completa do sistema original (procedural), migrando-o para uma arquitetura robusta baseada em **Orientação a Objetos (POO)** e **Domain-Driven Design (DDD)**.

## 🚀 O Cenário (Business Case)
A diretoria do FIAP Bank aprovou o fluxo de telas da versão Alpha, mas a equipe de Arquitetura reprovou o código-fonte por vazamento de regras de negócio e uso excessivo de variáveis globais. A missão desta versão Beta foi reestruturar o sistema dividindo responsabilidades e implementando um histórico de movimentações detalhado, sem utilizar nenhum tipo primitivo (`int`, `double`, etc).

## 🛠️ Tecnologias e Conceitos Aplicados
* **Linguagem:** Java 17+
* **Arquitetura:** Camadas (Presentation, Application, Model, Infrastructure)
* **Domain-Driven Design (DDD):** * Separação clara entre Entidades (`Cliente`, `Conta`) e Value Objects (`Dinheiro`, `ContaAcesso`, `Movimentacao`).
* **Design Patterns:**
  * **Factory & Singleton:** Implementados na classe `ContaFactory` para centralizar e padronizar a criação das contas.
  * **Template Method:** Implementado na superclasse abstrata `Conta` para ditar o algoritmo base de saques, delegando a cobrança de taxas (`aplicarRegraDeTaxa()`) para as subclasses polimórficas (`ContaCorrente` e `ContaPoupanca`).
* **Segurança e Precisão:** * Abandono 100% de tipos primitivos (Uso exclusivo de Wrappers como `Integer`, `Boolean`).
  * Cálculos financeiros utilizando `BigDecimal` para evitar falhas de arredondamento.

## 📂 Estrutura de Diretórios (Pacotes)

O projeto respeita rigorosamente a divisão de responsabilidades:

```text
src/
└── br/com/fiapbank/
    ├── application/       # Orquestração (Main, ContaService, AutorizacaoService, Factory)
    ├── infrastructure/    # Integrações e persistência de dados (Mock/Memória)
    ├── model/             # Coração do negócio (Entidades, Regras Invariantes, Enums)
    └── presentation/      # Interface com o usuário (TerminalBancarioController, Console, Scanner)
