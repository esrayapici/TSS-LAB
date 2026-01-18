package triangle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TriangleClassifierTest {

    // Tests for equilateral triangles: all sides equal
    @Test
    void testEquilateral() {
        assertEquals("Equilateral", TriangleClassifier.classify(3, 3, 3));
        assertEquals("Equilateral", TriangleClassifier.classify(10, 10, 10));
        assertEquals("Equilateral", TriangleClassifier.classify(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
    }

    // Tests for isosceles triangles: exactly two sides equal
    @Test
    void testIsosceles() {
        assertEquals("Isosceles", TriangleClassifier.classify(5, 5, 4));
        assertEquals("Isosceles", TriangleClassifier.classify(4, 5, 5));
        assertEquals("Isosceles", TriangleClassifier.classify(5, 4, 5));
    }

    // Test for scalene triangle: all sides different
    @Test
    void testScalene() {
        assertEquals("Scalene", TriangleClassifier.classify(6, 7, 8));
    }

    // Tests for invalid input: zero or negative side lengths (MC/DC + mutation detection)
    @Test
    void testInvalidSidesZeroOrNegative() {
        assertEquals("Invalid", TriangleClassifier.classify(0, 4, 5));
        assertEquals("Invalid", TriangleClassifier.classify(-1, 4, 5));
        assertEquals("Invalid", TriangleClassifier.classify(4, 0, 5));
        assertEquals("Invalid", TriangleClassifier.classify(4, -1, 5));
        assertEquals("Invalid", TriangleClassifier.classify(4, 5, 0));
        assertEquals("Invalid", TriangleClassifier.classify(4, 5, -1));
    }

    // Triangle inequality boundary cases and violations
    @Test
    void testTriangleInequality() {
        assertEquals("Invalid", TriangleClassifier.classify(1, 2, 3));  // a + b == c
        assertEquals("Invalid", TriangleClassifier.classify(10, 1, 1)); // a > b + c
        assertEquals("Invalid", TriangleClassifier.classify(1, 10, 1)); // b > a + c
        assertEquals("Invalid", TriangleClassifier.classify(1, 1, 10)); // c > a + b
    }
   // Tests edge case for overflow prevention in triangle inequality
    @Test
    void testOverflowPrevention() {
        int a = Integer.MAX_VALUE;
        int b = 1;
        int c = Integer.MAX_VALUE;
        assertEquals("Isosceles", TriangleClassifier.classify(a, b, c));
    }

    // Sanity check: ensure the main method runs without throwing any exceptions
    @Test
    void testMainMethodRuns() {
        assertDoesNotThrow(() -> TriangleClassifier.main(new String[]{}));
    }
    // Captures and verifies expected output from the main method
    @Test
    void testMainOutput() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        TriangleClassifier.main(new String[]{});

        String output = out.toString().trim();
        assertTrue(output.contains("Equilateral"));
        assertTrue(output.contains("Scalene"));
        assertTrue(output.contains("Invalid"));

        System.setOut(System.out); // Restore original output stream
    }
}
