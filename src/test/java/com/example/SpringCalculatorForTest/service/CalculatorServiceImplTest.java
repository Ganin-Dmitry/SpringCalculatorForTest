package com.example.SpringCalculatorForTest.service;

import com.example.SpringCalculatorForTest.CalculatorServiceImpl;
import com.example.SpringCalculatorForTest.constants.CalculatorServiceImplTestConstants;
import org.junit.jupiter.api.Test;

import static com.example.SpringCalculatorForTest.constants.CalculatorServiceImplTestConstants.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceImplTest {

    private final CalculatorServiceImpl out = new CalculatorServiceImpl();

    @Test
    public void testingTheOperationOfThePlusMethod () {
        Integer result = out.plus(ONE_FIRST_NUMBER, ONE_LAST_NUMBER);
        assertEquals(ONE_PLUS_NUMBER, result);
        result = out.plus(TWO_FIRST_NUMBER, TWO_LAST_NUMBER);
        assertEquals(TWO_PLUS_NUMBER, result);
    }

    @Test
    public void testingTheOperationOfTheMinusMethod () {
        Integer result = out.minus(ONE_FIRST_NUMBER, ONE_LAST_NUMBER);
        assertEquals(ONE_MINUS_NUMBER, result);
        result = out.minus(TWO_FIRST_NUMBER, TWO_LAST_NUMBER);
        assertEquals(TWO_MINUS_NUMBER, result);
    }

    @Test
    public void testingTheOperationOfTheMultiplyMethod () {
        Integer result = out.multiply(ONE_FIRST_NUMBER, ONE_LAST_NUMBER);
        assertEquals(ONE_MULTIPLY_NUMBER, result);
        result = out.multiply(TWO_FIRST_NUMBER, TWO_LAST_NUMBER);
        assertEquals(TWO_MULTIPLY_NUMBER, result);
    }

    @Test
    public void testingTheOperationOfTheDivideMethod () {
        Float result = out.divide(ONE_FIRST_NUMBER, ONE_LAST_NUMBER);
        assertEquals(ONE_DIVIDE_NUMBER, result);
        result = out.divide(TWO_FIRST_NUMBER, TWO_LAST_NUMBER);
        assertEquals(TWO_DIVIDE_NUMBER, result);
    }

    @Test
    public void testingTheOperationOfTheDivideMethodWithAnLastNumberOfZero () {
        assertThrows(IllegalArgumentException.class,
                () -> out.divide(ONE_FIRST_NUMBER, CalculatorServiceImplTestConstants.DEFAULT_NUMBER));
    }

    @Test
    public void testingTheOperationOfTheMethodWithAnArgumentOfNull () {
        assertThrows(NullPointerException.class,
                () -> out.plus(EMPTY_NUMBER, ONE_FIRST_NUMBER));
        assertThrows(NullPointerException.class,
                () -> out.minus(EMPTY_NUMBER, ONE_FIRST_NUMBER));
        assertThrows(NullPointerException.class,
                () -> out.multiply(EMPTY_NUMBER, ONE_FIRST_NUMBER));
        assertThrows(NullPointerException.class,
                () -> out.divide(EMPTY_NUMBER, ONE_FIRST_NUMBER));
    }

}
