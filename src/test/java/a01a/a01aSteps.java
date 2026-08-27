package a01a;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.util.Optional;

public class a01aSteps {
    private Logic logic;

    @Given("a new game with a grid of size {int}")
    public void aNewGameWithAGridOfSize(int size) {
        this.logic = new LogicImpl(size);
    }

    @Given("the cell at position \\({int}, {int}) is marked with {int}")
    public void theCellAtPositionIsMarkedWith(int arg0, int arg1, int arg2) {
        this.logic.hit(new Position(arg0, arg1));
        Assertions.assertEquals(arg2, this.logic.getMark(new Position(arg0, arg1)).orElse(-1));
    }

    @When("the user selects the cell at position \\({int}, {int})")
    public void theUserSelectsTheCellAtPosition(int x, int y) {
        this.logic.hit(new Position(x, y));
    }

    @When("the user selects a non-adjacent cell at position \\({int}, {int})")
    public void theUserSelectsANonAdjacentCellAtPosition(int x, int y) {
        this.logic.hit(new Position(x, y));
    }

    @Then("the cell at position \\({int}, {int}) should be marked with the number {int}")
    public void theCellAtPositionShouldBeMarkedWithTheNumber(int x, int y, int expectedMark) {
        Optional<Integer> mark = this.logic.getMark(new Position(x, y));

        Assertions.assertTrue(mark.isPresent(), "The cell should be marked but it is empty");
        Assertions.assertEquals(expectedMark, mark.get(), "The cell mark is incorrect");
    }

    @Then("the cell at position \\({int}, {int}) should still be marked with {int}")
    public void theCellAtPositionShouldStillBeMarkedWith(int x, int y, int expectedMark) {
        theCellAtPositionShouldBeMarkedWithTheNumber(x, y, expectedMark);
    }

    @Then("the total number of marked cells should be {int}")
    public void theTotalNumberOfMarkedCellsShouldBe(int expectedTotal) {
        int count = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (logic.getMark(new Position(i, j)).isPresent()) {
                    count++;
                }
            }
        }
        Assertions.assertEquals(expectedTotal, count, "The total number of marked cells is wrong");
    }


    @When("the user selects an adjacent cell at position \\({int}, {int})")
    public void theUserSelectsAnAdjacentCellAtPosition(int x, int y) {
        this.logic.hit(new Position(x, y));
    }

    @Then("the cell at position \\({int}, {int}) should not be marked")
    public void theCellAtPositionShouldNotBeMarked(int x, int y) {
        Optional<Integer> mark = this.logic.getMark(new Position(x, y));
        Assertions.assertTrue(mark.isEmpty(), "The cell should be empty");
    }

    @Then("the mark {int} should move to position \\({int}, {int})")
    public void theMarkShouldMoveToPosition(int expectedMark, int x, int y) {
        Optional<Integer> mark = this.logic.getMark(new Position(x, y));
        Assertions.assertTrue(mark.isPresent(), "The target cell is empty");
        Assertions.assertEquals(expectedMark, mark.get(), "The mark is incorrect");
    }

    @Then("the cell at position \\({int}, {int}) should be empty")
    public void theCellAtPositionShouldBeEmpty(int x, int y) {
        Optional<Integer> mark = this.logic.getMark(new Position(x, y));
        Assertions.assertTrue(mark.isEmpty(), "The old position should be empty after movement");
    }

    @Given("the movement phase has been triggered by clicking the adjacent cell at \\({int}, {int})")
    public void theMovementPhaseHasBeenTriggered(int x, int y) {
        this.logic.hit(new Position(x, y));
    }

    @When("the user clicks any cell, for example at position \\({int}, {int})")
    public void theUserClicksAnyCellForExampleAtPosition(int x, int y) {
        this.logic.hit(new Position(x, y));
    }

    @When("the user clicks another cell, for example at position \\({int}, {int})")
    public void theUserClicksAnotherCellForExampleAtPosition(int x, int y) {
        this.logic.hit(new Position(x, y));
    }

    @When("the user clicks any cell to move the marks again")
    public void theUserClicksAnyCellToMoveTheMarksAgain() {
        this.logic.hit(new Position(0, 0));
    }

    @Then("the game should be over")
    public void theGameShouldBeOver() {
        Assertions.assertTrue(this.logic.isOver(), "The game should be over, but it is still running");
    }
}
