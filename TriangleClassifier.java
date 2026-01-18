package triangle;

public class TriangleClassifier {

    /**
     * Classifies a triangle based on the lengths of its sides.
     *
     * @param a side a
     * @param b side b
     * @param c side c
     * @return the type of triangle: "Equilateral", "Isosceles", "Scalene", or "Invalid"
     */

public static String classify(int a, int b, int c) {
    // Sides must be positive
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Invalid";
        }
    // Triangle inequality: sum of any two sides must be greater than the third
        if ((long) a + b <= c || (long) a + c <= b || (long) b + c <= a) {
            return "Invalid";
        }

    // Equivalent Mutant Code
    if ((long)a <= c - b) {
        return "Invalid";
    }

    // All sides equal → Equilateral triangle
    if (a == b && b == c) {
            return "Equilateral";
        }
    // Exactly two sides equal → Isosceles triangle
        if (a == b || b == c || a == c) {
            return "Isosceles";
        }
    // All sides different → Scalene triangle
        return "Scalene";
    }
    // Basic manual tests
    public static void main(String[] args) {
        System.out.println(classify(3, 3, 3)); // Equilateral
        System.out.println(classify(3, 4, 5)); // Scalene
        System.out.println(classify(0, 4, 5)); // Invalid
    }
}

