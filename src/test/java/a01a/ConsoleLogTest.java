package a01a;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsoleLogTest {

    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream standardOut = System.out;
    private ConsoleLog consoleLog;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
        consoleLog = new ConsoleLog();
    }

    @AfterEach
    void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    @DisplayName("info() should print the exact message to System.out followed by a newline")
    void testInfoPrintsMessageToConsole() {
        String message = "Test message";

        consoleLog.info(message);

        String expectedOutput = message + System.lineSeparator();
        assertEquals(expectedOutput, outputStreamCaptor.toString());
    }

    @Test
    @DisplayName("info() should correctly handle an empty string")
    void testInfoPrintsEmptyString() {
        consoleLog.info("");

        String expectedOutput = System.lineSeparator();
        assertEquals(expectedOutput, outputStreamCaptor.toString());
    }
}