package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {

    private MathUtils mathUtils;

    @BeforeEach
    void setUp() {
        mathUtils = new MathUtils();
        System.out.println("Setting up MathUtils object before test.");
    }

    @AfterEach
    void tearDown() {
        mathUtils = null;
        System.out.println("Cleaning up after test.");
    }

    @Test
    void testAddPositiveNumbers() {
        assertEquals(10, mathUtils.add(7, 3));
    }

    @Test
    void testAddNegativeNumbers() {
        assertEquals(-10, mathUtils.add(-7, -3));
    }

    @Test
    void testAddPositiveAndNegativeNumber() {
        assertEquals(4, mathUtils.add(7, -3));
    }

    @Test
    void testSubtractPositiveNumbers() {
        assertEquals(4, mathUtils.subtract(7, 3));
    }

    @Test
    void testSubtractNegativeNumbers() {
        assertEquals(-4, mathUtils.subtract(-7, -3));
    }

    @Test
    void testMultiplyPositiveNumbers() {
        assertEquals(21, mathUtils.multiply(7, 3));
    }

    @Test
    void testMultiplyByZero() {
        assertEquals(0, mathUtils.multiply(7, 0));
    }

    @Test
    void testMultiplyNegativeNumbers() {
        assertEquals(21, mathUtils.multiply(-7, -3));
    }

    @Test
    void testDividePositiveNumbers() {
        assertEquals(2.5, mathUtils.divide(10, 4), 0.001);
    }

    @Test
    void testDivideNegativeNumbers() {
        assertEquals(2.5, mathUtils.divide(-10, -4), 0.001);
    }

    @Test
    void testDivideByZero() {
        assertEquals(-1.0, mathUtils.divide(10, 0), 0.001);
    }

    @Test
    void testDivideZeroByNumber() {
        assertEquals(0.0, mathUtils.divide(0, 5), 0.001);
    }
}