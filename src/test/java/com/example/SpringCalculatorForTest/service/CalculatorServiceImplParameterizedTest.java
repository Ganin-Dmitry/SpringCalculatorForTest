package com.example.SpringCalculatorForTest.service;

import com.example.SpringCalculatorForTest.CalculatorServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static com.example.SpringCalculatorForTest.constants.CalculatorServiceImplTestConstants.*;

public class CalculatorServiceImplParameterizedTest {

    private final CalculatorServiceImpl out = new CalculatorServiceImpl();

    public static Stream<Arguments> plusParamsForTest () {
        return Stream.of(
            Arguments.of(ONE_FIRST_NUMBER, ONE_LAST_NUMBER, ONE_PLUS_NUMBER),
            Arguments.of(TWO_FIRST_NUMBER, TWO_LAST_NUMBER, TWO_PLUS_NUMBER)
        );
    }

    public static Stream<Arguments> minusParamsForTest () {
        return Stream.of(
                Arguments.of(ONE_FIRST_NUMBER, ONE_LAST_NUMBER, ONE_MINUS_NUMBER),
                Arguments.of(TWO_FIRST_NUMBER, TWO_LAST_NUMBER, TWO_MINUS_NUMBER)
        );
    }

    public static Stream<Arguments> multiplyParamsForTest () {
        return Stream.of(
                Arguments.of(ONE_FIRST_NUMBER, ONE_LAST_NUMBER, ONE_MULTIPLY_NUMBER),
                Arguments.of(TWO_FIRST_NUMBER, TWO_LAST_NUMBER, TWO_MULTIPLY_NUMBER)
        );
    }

    public static Stream<Arguments> divideParamsForTest () {
        return Stream.of(
                Arguments.of(ONE_FIRST_NUMBER, ONE_LAST_NUMBER, ONE_DIVIDE_NUMBER),
                Arguments.of(TWO_FIRST_NUMBER, TWO_LAST_NUMBER, TWO_DIVIDE_NUMBER)
        );
    }

    @ParameterizedTest
    @MethodSource("plusParamsForTest")
    public void testingTheOperationOfThePlusMethod (
            Integer firstNum,
            Integer lastNum,
            Integer expectedResult){
        Integer result = out.plus(firstNum, lastNum);
        Assertions.assertEquals(expectedResult, result);
    }

    @ParameterizedTest
    @MethodSource("minusParamsForTest")
    public void testingTheOperationOfTheMinusMethod (
            Integer firstNum,
            Integer lastNum,
            Integer expectedResult){
        Integer result = out.minus(firstNum, lastNum);
        Assertions.assertEquals(expectedResult, result);
    }

    @ParameterizedTest
    @MethodSource("multiplyParamsForTest")
    public void testingTheOperationOfTheMultiplyMethod (
            Integer firstNum,
            Integer lastNum,
            Integer expectedResult){
        Integer result = out.multiply(firstNum, lastNum);
        Assertions.assertEquals(expectedResult, result);
    }

    @ParameterizedTest
    @MethodSource("divideParamsForTest")
    public void testingTheOperationOfTheDivideMethod (
            Integer firstNum,
            Integer lastNum,
            Float expectedResult){
        Float result = out.divide(firstNum, lastNum);
        Assertions.assertEquals(expectedResult, result);
    }
}
