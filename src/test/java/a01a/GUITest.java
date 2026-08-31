package a01a;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GUITest {

    private Logic logicMock;
    private GUI gui;
    private final int SIZE = 3;

    @BeforeEach
    void setUp() {
        logicMock = mock(Logic.class);
        gui = new GUI(SIZE, logicMock);

        when(logicMock.isOver()).thenReturn(false);
    }

    @Test
    @DisplayName("Clicking a button should invoke hit() with the correct mapped Position")
    void testButtonClickTriggersHitOnCorrectPosition() {
        when(logicMock.hit(any(Position.class))).thenReturn(Optional.of(1));
        when(logicMock.getMark(any(Position.class))).thenReturn(Optional.empty());

        JButton targetButton = getButtonAtIndex(4);
        targetButton.doClick();

        verify(logicMock, times(1)).hit(new Position(1, 1));
    }

    @Test
    @DisplayName("Button text should update to the mark value when getMark() returns a number")
    void testButtonTextUpdatesWithMarkValue() {
        Position pos = new Position(0, 0);
        when(logicMock.hit(pos)).thenReturn(Optional.of(1));

        when(logicMock.getMark(pos)).thenReturn(Optional.of(1));
        when(logicMock.getMark(argThat(p -> !p.equals(pos)))).thenReturn(Optional.empty());

        JButton firstButton = getButtonAtIndex(0);
        firstButton.doClick();

        assertEquals("1", firstButton.getText());
    }

    @Test
    @DisplayName("Button text should update to a blank space when getMark() returns empty")
    void testButtonTextUpdatesToSpaceWhenEmpty() {
        when(logicMock.hit(any(Position.class))).thenReturn(Optional.empty());
        when(logicMock.getMark(any(Position.class))).thenReturn(Optional.empty());

        JButton firstButton = getButtonAtIndex(0);
        firstButton.setText("OldText");

        firstButton.doClick();

        assertEquals(" ", firstButton.getText());
    }

    @Test
    @DisplayName("Clicking any button should trigger an isOver() check")
    void testButtonClickTriggersIsOverCheck() {
        when(logicMock.hit(any(Position.class))).thenReturn(Optional.empty());
        when(logicMock.getMark(any(Position.class))).thenReturn(Optional.empty());

        JButton button = getButtonAtIndex(0);
        button.doClick();

        verify(logicMock, times(1)).isOver();
    }

    /**
     * Helper method to extract a JButton from the GUI's grid layout.
     */
    private JButton getButtonAtIndex(int index) {
        JPanel panel = (JPanel) gui.getContentPane().getComponent(0);
        return (JButton) panel.getComponent(index);
    }
}