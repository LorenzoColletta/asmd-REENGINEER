package a01a;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class LogicLogDecoratorTest {

    private Logic delegateMock;
    private Log logMock;
    private LogicLogDecorator decorator;
    private final Position testPosition = new Position(2, 2);

    @BeforeEach
    void setUp() {
        delegateMock = mock(Logic.class);
        logMock = mock(Log.class);
        decorator = new LogicLogDecorator(delegateMock, logMock);
    }

    @Test
    @DisplayName("the value of newly selected cell is logged")
    void testHitLogsSelectionValue() {
        when(delegateMock.hit(testPosition)).thenReturn(Optional.of(1));

        Optional<Integer> result = decorator.hit(testPosition);

        assertEquals(Optional.of(1), result);
        verify(logMock).info(contains("Valore: 1"));
    }

    @Test
    @DisplayName("Non-ending hits log the expected message")
    void testHitLogsMovementWhenNotOver() {
        when(delegateMock.hit(testPosition)).thenReturn(Optional.empty());
        when(delegateMock.isOver()).thenReturn(false);

        decorator.hit(testPosition);

        verify(logMock).info(contains("Movimento"));
    }

    @Test
    @DisplayName("An ending hit logs the game over")
    void testHitLogsGameOver() {
        when(delegateMock.hit(testPosition)).thenReturn(Optional.empty());
        when(delegateMock.isOver()).thenReturn(true);

        decorator.hit(testPosition);

        verify(logMock).info(contains("Termine del gioco"));
    }

    @Test
    @DisplayName("getMark and isOver don't trigger any logging message")
    void testDelegationWithoutLogs() {
        when(delegateMock.getMark(testPosition)).thenReturn(Optional.of(5));
        when(delegateMock.isOver()).thenReturn(true);

        assertEquals(Optional.of(5), decorator.getMark(testPosition));
        assertTrue(decorator.isOver());

        verifyNoInteractions(logMock);
    }
}