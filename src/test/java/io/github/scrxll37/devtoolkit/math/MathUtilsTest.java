package io.github.scrxll37.devtoolkit.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MathUtilsTest {
    @Test
    void gcdHandlesSignsAndZero() {
        assertEquals(6, MathUtils.gcd(54, 24));
        assertEquals(6, MathUtils.gcd(-54, 24));
        assertEquals(5, MathUtils.gcd(0, -5));
        assertEquals(2, MathUtils.gcd(Long.MIN_VALUE, 2));
        assertEquals(0, MathUtils.gcd(0, 0));
    }

    @Test
    void gcdThrowsWhenResultCannotFitInLong() {
        assertThrows(ArithmeticException.class, () -> MathUtils.gcd(Long.MIN_VALUE, 0));
    }

    @Test
    void lcmHandlesSignsAndZero() {
        assertEquals(42, MathUtils.lcm(21, 6));
        assertEquals(42, MathUtils.lcm(-21, 6));
        assertEquals(0, MathUtils.lcm(0, Long.MAX_VALUE));
    }

    @Test
    void lcmThrowsOnOverflow() {
        assertThrows(ArithmeticException.class, () -> MathUtils.lcm(Long.MAX_VALUE, 2));
    }

    @Test
    void primeCheckHandlesSmallAndCompositeValues() {
        assertFalse(MathUtils.isPrime(Integer.MIN_VALUE));
        assertFalse(MathUtils.isPrime(-1));
        assertFalse(MathUtils.isPrime(0));
        assertFalse(MathUtils.isPrime(1));
        assertTrue(MathUtils.isPrime(2));
        assertTrue(MathUtils.isPrime(97));
        assertFalse(MathUtils.isPrime(100));
    }

    @Test
    void factorialHandlesBoundariesAndOverflow() {
        assertEquals(1, MathUtils.factorial(0));
        assertEquals(120, MathUtils.factorial(5));
        assertEquals(2_432_902_008_176_640_000L, MathUtils.factorial(20));
        assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(-1));
        assertThrows(ArithmeticException.class, () -> MathUtils.factorial(21));
    }

    @Test
    void fibonacciHandlesBoundariesAndOverflow() {
        assertEquals(0, MathUtils.fibonacci(0));
        assertEquals(1, MathUtils.fibonacci(1));
        assertEquals(55, MathUtils.fibonacci(10));
        assertEquals(7_540_113_804_746_346_429L, MathUtils.fibonacci(92));
        assertThrows(IllegalArgumentException.class, () -> MathUtils.fibonacci(-1));
        assertThrows(ArithmeticException.class, () -> MathUtils.fibonacci(93));
    }
}
