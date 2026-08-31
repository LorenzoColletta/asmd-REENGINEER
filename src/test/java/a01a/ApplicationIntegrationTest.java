package a01a;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class ApplicationIntegrationTest {

    private Log logMock;
    private Logic realLogic;
    private Logic decorator;
    private final int SIZE = 5;

    @BeforeEach
    void setUp() {
        logMock = mock(Log.class);

        realLogic = new LogicImpl(SIZE);
        decorator = new LogicLogDecorator(realLogic, logMock);
    }

    @Test
    @DisplayName("Logic and Decorator integration: real state changes should trigger correct logs")
    void testLogicAndDecoratorIntegration() {
        Optional<Integer> result = decorator.hit(new Position(2, 2));

        assertEquals(Optional.of(1), result);
        assertEquals(Optional.of(1), decorator.getMark(new Position(2, 2)));

        verify(logMock, times(1)).info(anyString());

        decorator.hit(new Position(2, 3));

        assertTrue(decorator.getMark(new Position(2, 2)).isEmpty());
        assertEquals(Optional.of(1), decorator.getMark(new Position(3, 1)));
        verify(logMock, times(2)).info(anyString());
    }

    @Test
    @DisplayName("GUI, Decorator and Logic integration: UI click should update real model and trigger log")
    void testGuiToModelIntegration() {
        GUI gui = new GUI(SIZE, decorator);

        JPanel panel = (JPanel) gui.getContentPane().getComponent(0);
        JButton firstButton = (JButton) panel.getComponent(0);

        firstButton.doClick();

        assertEquals("1", firstButton.getText());
        assertEquals(Optional.of(1), realLogic.getMark(new Position(0, 0)));
        verify(logMock, times(1)).info(anyString());
    }
}
