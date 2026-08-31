package a01a;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class LogicImplTest {

    private Logic logic;
    private final int SIZE = 5;

    @BeforeEach
    void setUp() {
        this.logic = new LogicImpl(SIZE);
    }

    @Test
    @DisplayName("game initialization")
    void testInitialState() {
        assertFalse(this.logic.isOver());
        assertTrue(this.logic.getMark(new Position(0, 0)).isEmpty());
    }

    @Test
    @DisplayName("Single cell selection")
    void testSingleCellSelection() {
        Optional<Integer> result = this.logic.hit(new Position(2, 2));

        assertEquals(Optional.of(1), result);
        assertEquals(Optional.of(1), this.logic.getMark(new Position(2, 2)));
    }

    @Test
    @DisplayName("Multiple non adjacent cells selection")
    void testMultipleNonAdjacentCellSelection() {
        this.logic.hit(new Position(0, 0));
        Optional<Integer> result2 = this.logic.hit(new Position(2, 2));
        Optional<Integer> result3 = this.logic.hit(new Position(4, 4));

        assertEquals(Optional.of(2), result2);
        assertEquals(Optional.of(3), result3);
        assertEquals(Optional.of(1), this.logic.getMark(new Position(0, 0)));
        assertEquals(Optional.of(2), this.logic.getMark(new Position(2, 2)));
    }

    @Test
    @DisplayName("Trigger movement")
    void testHitAdjacentCellTriggersMovement() {
        this.logic.hit(new Position(2, 2));

        Optional<Integer> result = this.logic.hit(new Position(2, 3));

        assertTrue(result.isEmpty());
        assertTrue(this.logic.getMark(new Position(2, 2)).isEmpty());
        assertEquals(Optional.of(1), this.logic.getMark(new Position(3, 1)));
    }

    @Test
    @DisplayName("Move continuously after triggering movement")
    void testContinuousMovement() {
        this.logic.hit(new Position(1, 3));
        this.logic.hit(new Position(1, 4));
        this.logic.hit(new Position(0, 0));

        assertTrue(this.logic.getMark(new Position(2, 2)).isEmpty());
        assertEquals(Optional.of(1), this.logic.getMark(new Position(3, 1)));
    }

    @Test
    @DisplayName("isOver returns True when hitting right border")
    void testGameOverOnRightBorder() {
        this.logic.hit(new Position(SIZE - 2, 5));
        this.logic.hit(new Position(SIZE - 2, 6));
        this.logic.hit(new Position(0, 0));

        assertTrue(this.logic.isOver());
        assertTrue(this.logic.hit(new Position(0, 0)).isEmpty());
    }

    @Test
    @DisplayName("isOver returns True when hitting top border")
    void testGameOverOnTopBorder() {
        this.logic.hit(new Position(2, 1));
        this.logic.hit(new Position(2, 2));
        this.logic.hit(new Position(0, 0));

        assertTrue(this.logic.isOver());
    }
}