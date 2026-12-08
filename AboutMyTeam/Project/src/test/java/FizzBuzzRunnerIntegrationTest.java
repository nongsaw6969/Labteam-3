import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class FizzBuzzRunnerIntegrationTest {
    @Test
    void printsFizzBuzzResultsForNumbersOneThroughOneHundred() throws Exception {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8.name()));
            FizzBuzzRunner.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String[] lines = output.toString(StandardCharsets.UTF_8.name()).split("\\r?\\n");
        assertEquals(100, lines.length);
        assertEquals("Fizz", lines[2]);
        assertEquals("Buzz", lines[4]);
        assertEquals("FizzBuzz", lines[14]);
        assertEquals("Buzz", lines[99]);
    }
}
