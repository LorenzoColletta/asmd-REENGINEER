Feature: Continuous top-right movement of marked cells
  As a user
  I want to click any cell after the movement phase has started
  So that all marked cells shift one step further to the top-right

  Background:
    Given a new game with a grid of size 10
    And the cell at position (2, 5) is marked with 1
    And the cell at position (4, 7) is marked with 2
    And the movement phase has been triggered by clicking the adjacent cell at (2, 6)

  Scenario: Shifting cells by clicking an arbitrary cell
    When the user clicks any cell, for example at position (0, 0)
    Then the mark 1 should move to position (4, 3)
    And the mark 2 should move to position (6, 5)

  Scenario: Multiple clicks cause multiple consecutive shifts
    When the user clicks any cell, for example at position (0, 0)
    And the user clicks another cell, for example at position (9, 9)
    Then the mark 1 should move to position (5, 2)
    And the mark 2 should move to position (7, 4)