package io.github.scrxll37.devtoolkit.math;

import java.math.BigInteger;

/**
 * Common integer mathematics operations.
 */
public final class MathUtils {
    private MathUtils() {
    }

    /**
     * Calculates the greatest common divisor of two values.
     *
     * @param first first value
     * @param second second value
     * @return the non-negative greatest common divisor; returns {@code 0} for (0, 0)
     * @throws ArithmeticException if the result cannot be represented as a {@code long}
     */
    public static long gcd(long first, long second) {
        return BigInteger.valueOf(first)
                .abs()
                .gcd(BigInteger.valueOf(second).abs())
                .longValueExact();
    }

    /**
     * Calculates the least common multiple of two values.
     *
     * @param first first value
     * @param second second value
     * @return the non-negative least common multiple, or {@code 0} if either value is zero
     * @throws ArithmeticException if the result cannot be represented as a {@code long}
     */
    public static long lcm(long first, long second) {
        if (first == 0 || second == 0) {
            return 0;
        }
        long divisor = gcd(first, second);
        return Math.multiplyExact(Math.absExact(first / divisor), Math.absExact(second));
    }

    /**
     * Determines whether an integer is prime.
     *
     * @param number integer to check
     * @return {@code true} when {@code number} is prime
     */
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculates the factorial of a non-negative integer.
     *
     * @param number value whose factorial is calculated
     * @return {@code number!}
     * @throws IllegalArgumentException if {@code number} is negative
     * @throws ArithmeticException if the result exceeds the {@code long} range
     */
    public static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("number must be non-negative");
        }
        long result = 1;
        for (int factor = 2; factor <= number; factor++) {
            result = Math.multiplyExact(result, factor);
        }
        return result;
    }

    /**
     * Returns the value at an index in the Fibonacci sequence, starting with
     * {@code F(0) = 0} and {@code F(1) = 1}.
     *
     * @param index zero-based sequence index
     * @return the Fibonacci value at {@code index}
     * @throws IllegalArgumentException if {@code index} is negative
     * @throws ArithmeticException if the result exceeds the {@code long} range
     */
    public static long fibonacci(int index) {
        if (index < 0) {
            throw new IllegalArgumentException("index must be non-negative");
        }
        if (index == 0) {
            return 0;
        }
        long previous = 0;
        long current = 1;
        for (int i = 2; i <= index; i++) {
            long next = Math.addExact(previous, current);
            previous = current;
            current = next;
        }
        return current;
    }
}
