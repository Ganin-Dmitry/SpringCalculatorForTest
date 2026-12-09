package com.example.SpringCalculatorForTest.controller;


import com.example.SpringCalculatorForTest.CalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    private final CalculatorService service;
    public CalculatorController (CalculatorService service) {
        this.service = service;
    }

    @GetMapping
    public String startView () {
        return "Добро пожаловать в калькулятор!";
    }

    @GetMapping("/plus")
    public String plus (@RequestParam(required = false) Integer firstNum,
                        @RequestParam(required = false) Integer lastNum) {
        return firstNum + " + " + lastNum + " = " + service.plus(firstNum, lastNum);
    }

    @GetMapping("/minus")
    public String minus (@RequestParam(required = false) Integer firstNum,
                         @RequestParam(required = false) Integer lastNum) {
        return firstNum + " - " + lastNum + " = " + service.minus(firstNum, lastNum);
    }

    @GetMapping("/multiply")
    public String multiply (@RequestParam(required = false) Integer firstNum,
                            @RequestParam(required = false) Integer lastNum) {
        return firstNum + " * " + lastNum + " = " + service.multiply(firstNum, lastNum);
    }

    @GetMapping("/divide")
    public String divide (@RequestParam(required = false) Integer firstNum,
                          @RequestParam(required = false) Integer lastNum) {
        return firstNum + " / " + lastNum + " = " + service.divide(firstNum, lastNum);
    }

}
