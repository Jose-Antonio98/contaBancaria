# Sistema Bancário em Java

## Sobre o projeto

Este projeto foi desenvolvido com o objetivo de praticar os fundamentos de Programação Orientada a Objetos (POO) utilizando Java.

A proposta não é criar um sistema bancário completo ou pronto para produção, mas sim aplicar conceitos importantes da linguagem através de um projeto simples, organizado e evoluído gradualmente durante o aprendizado.

Durante o desenvolvimento, o foco foi entender e praticar conceitos como:

* Classes e objetos
* Encapsulamento
* Interfaces
* Construtores
* Métodos
* Validações
* Tratamento de exceções
* Organização em pacotes
* Separação de responsabilidades
* Navegação por menus

## Funcionalidades

Atualmente o sistema permite:

* Criar uma conta bancária
* Realizar login utilizando CPF
* Consultar informações da conta
* Consultar saldo
* Consultar informações do cheque especial
* Realizar depósitos
* Realizar saques
* Pagar boletos
* Verificar utilização do cheque especial

## Regras de negócio

O cheque especial é definido no momento da criação da conta:

* Depósitos iniciais de até R$ 500,00 recebem R$ 50,00 de cheque especial.
* Depósitos iniciais acima de R$ 500,00 recebem um limite equivalente a 50% do valor depositado.

Quando o saldo disponível não é suficiente para realizar uma operação, o sistema utiliza automaticamente o cheque especial, respeitando o limite disponível.

Sobre o valor utilizado do cheque especial é aplicada uma taxa de 20%, conforme definido nos requisitos do desafio.

## Estrutura do projeto

O projeto foi dividido em pacotes para manter uma organização simples e facilitar o entendimento do código.

### model

Responsável pelas entidades do sistema.

* Conta
* Titular

### menu

Responsável pela interação com o usuário.

* Menu principal
* Menu da conta

### util

Responsável por funcionalidades auxiliares.

* Leitura de dados
* Validação de entradas
* Formatação de informações
* Métodos utilitários utilizados pelos menus

## Objetivo de aprendizado

Este projeto foi desenvolvido como exercício prático para consolidar conhecimentos de Java e Programação Orientada a Objetos.

A intenção foi priorizar clareza, organização e aprendizado dos conceitos fundamentais antes de avançar para recursos mais complexos como persistência de dados, banco de dados, múltiplas contas ou frameworks.

## Como executar

1. Clone o repositório.
2. Abra o projeto em sua IDE de preferência.
3. Execute a classe principal da aplicação.
4. Utilize o menu para criar uma conta e testar as operações disponíveis.

## Autor

Projeto desenvolvido para fins de estudo e prática de Java e Programação Orientada a Objetos.
