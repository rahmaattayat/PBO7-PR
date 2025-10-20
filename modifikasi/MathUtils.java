// ****************************************************************
// MathUtils.java
//
// Provides static mathematical utility functions. (Modified version)
// ****************************************************************
public class MathUtils {
    // -------------------------------------------------------------
    // Returns the factorial of the argument given
    // -------------------------------------------------------------
    public static int factorial(int n) {
        // Check for negative argument
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }

        // Check for argument that is too large (causes overflow for int)
        if (n > 16) {
            throw new IllegalArgumentException("Argument is too large (max 16 for int type).");
        }

        int fac = 1;
        for (int i = n; i > 0; i--) {
            fac *= i;
        }
        return fac;
    }
}