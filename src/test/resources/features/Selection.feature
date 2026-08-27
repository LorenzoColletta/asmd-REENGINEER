Feature: Incremental numbering of non-adjacent cells
  As a user
  I want to select non-adjacent cells on an empty grid
  So that they are marked with an incremental number representing the selection order

  Background:
    Given a new game with a grid of size 10

  Scenario: Numbering the first selected cell
    When the user selects the cell at position (2, 2)
    Then the cell at position (2, 2) should be marked with the number 1
    And the total number of marked cells should be 1

  Scenario: Numbering a second non-adjacent cell
    Given the cell at position (2, 2) is marked with 1
    When the user selects a non-adjacent cell at position (4, 4)
    Then the cell at position (4, 4) should be marked with the number 2
    And the cell at position (2, 2) should still be marked with 1
    And the total number of marked cells should be 2

  Scenario: Numbering multiple non-adjacent cells sequentially
    Given the cell at position (2, 2) is marked with 1
    And the cell at position (4, 4) is marked with 2
    When the user selects a non-adjacent cell at position (0, 0)
    Then the cell at position (0, 0) should be marked with the number 3