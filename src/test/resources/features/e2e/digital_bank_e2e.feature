@E2E
Feature: Money of a Digital Bank account
  As a client of Digital Bank
  I want to receive, withdraw and transfer money from the web application
  So that I can use my savings account safely

  Background:
    Given Ana is a client with a savings account funded with "200000"

  Scenario: Money comes in, goes out and moves to another client
    Given Luis is a client with a savings account funded with "0"
    When Ana withdraws "50000"
    And Ana transfers "30000" to the account of Luis with the description "Pago de arriendo"
    Then the movements of Ana should be "Transferencia saliente, Retiro, Depósito"
    And the available balance of Ana should be "120000"
    And the available balance of Luis should be "30000"

  Scenario Outline: A withdrawal that breaks a business rule is rejected
    When Ana withdraws "<amount>"
    Then Ana should see the error "<error>"
    And the available balance of Ana should be "200000"

    Examples:
      | amount    | error              |
      | 200000.01 | Saldo insuficiente |
      | 0         | Monto inválido     |

  Scenario: A blocked account cannot withdraw money
    Given the administrator blocked the account of Ana with the reason "Actividad sospechosa detectada"
    When Ana withdraws "50000"
    Then Ana should see the error "Cuenta no disponible"
    And the available balance of Ana should be "200000"
