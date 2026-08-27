Feature: Triggering the movement phase
  As a user
  I want to click on a cell adjacent to an already marked cell
  So that the selection phase ends and all marked cells move to the top-right

  Background:
    Given a new game with a grid of size 10

  Scenario: Clicking adjacent to a single selected cell
    Given the cell at position (2, 2) is marked with 1
    When the user selects an adjacent cell at position (2, 3)
    Then the cell at position (2, 3) should not be marked
    And the mark 1 should move to position (3, 1)
    And the cell at position (2, 2) should be empty

  Scenario: Clicking diagonally adjacent to one of multiple selected cells
    Given the cell at position (2, 2) is marked with 1
    And the cell at position (4, 4) is marked with 2
    When the user selects an adjacent cell at position (5, 5)
    Then the cell at position (5, 5) should not be marked
    And the mark 1 should move to position (3, 1)
    And the mark 2 should move to position (5, 3)
    And the cell at position (2, 2) should be empty
    And the cell at position (4, 4) should be empty
