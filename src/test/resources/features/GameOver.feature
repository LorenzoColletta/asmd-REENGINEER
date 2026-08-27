Feature: Game over on grid boundary exit
  As a user
  I want the game to terminate when any marked cell moves outside the grid boundaries
  So that the application closes correctly

  Background:
    Given a new game with a grid of size 10

  Scenario: A cell exits the grid from the top edge
    Given the cell at position (5, 1) is marked with 1
    And the movement phase has been triggered by clicking the adjacent cell at (5, 2)
    When the user clicks any cell to move the marks again
    Then the game should be over

  Scenario: A cell exits the grid from the right edge
    Given the cell at position (8, 5) is marked with 1
    And the movement phase has been triggered by clicking the adjacent cell at (8, 6)
    When the user clicks any cell to move the marks again
    Then the game should be over