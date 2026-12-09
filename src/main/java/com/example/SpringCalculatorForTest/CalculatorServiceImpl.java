package com.example.SpringCalculatorForTest;

import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService {
    @Override
    public Integer plus (Integer firstNum, Integer lastNum) {
        return firstNum + lastNum;
    }

    @Override
    public Integer minus (Integer firstNum, Integer lastNum) {
        return firstNum - lastNum;
    }

    @Override
    public Integer multiply (Integer firstNum, Integer lastNum) {
        return firstNum * lastNum;
    }

    @Override
    public Float divide (Integer firstNum, Integer lastNum) {
        if (lastNum == 0) {
            throw new IllegalArgumentException();
        }
        return (float)firstNum / lastNum;
    }
}
