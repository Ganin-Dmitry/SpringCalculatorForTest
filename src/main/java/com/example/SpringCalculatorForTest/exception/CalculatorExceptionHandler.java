package com.example.SpringCalculatorForTest.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CalculatorExceptionHandler {
    @ExceptionHandler(NullPointerException.class)
    public String nullPointer () {
        System.out.println("Один из аргументов отсутствует");
        return "Один из аргументов отсутствует";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String illegalArgument () {
        System.out.println("Неправильно введен один из аргументов");
        return "На ноль делить нельзя";
    }
}
