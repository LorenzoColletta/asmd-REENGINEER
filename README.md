# ASMD Reengineer tasks

This repo contains the execution of the subsequent tasks, developed on [this project](https://bitbucket.org/mviroli/oop2023-esami/src/master/a01a/sol2/).

## Branch `lab01-reengineer`: executes the Lab01 REENGINEER task

* Definition of four separate Gherkin specifications for behavior modeling: cell selection, transition to movement state, continuous movement, and termination condition.
* Implementation of test steps operating exclusively on the `Logic` interface, bypassing the presentation layer.
* No refactoring applied to the `LogicImpl` code.

---

## Branch `lab02-reengineer`: executes the Lab02 REENGINEER task

* Introduction of the `Log` interface and the `ConsoleLog` implementation for console output.
* Adoption of the Decorator pattern (`LogicLogDecorator`) to integrate log message generation based on system states, keeping the `LogicImpl` class unchanged.
* Modification of the `GUI` class constructor via Dependency Injection to receive the `Logic` instance from the outside.
* Implementation of isolated unit tests for the `LogicImpl`, `ConsoleLog`, `LogicLogDecorator`, and `GUI` components using JUnit 5 and Mockito.
* Implementation of integration tests focused on collaborations between `LogicImpl` and `LogicLogDecorator`, and between the `GUI` and the domain layer, isolating I/O operations through the use of Test Doubles for the `Log` component.
