package com.thiha.pro_management.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CalculatorDTO {

    private Double num1;
    private Double num2;
    private Double num3;

    @JsonProperty("num41")
    private Double num4;

    public Double getNum1() {
        return num1;
    }

    public CalculatorDTO setNum1(Double num1) {
        this.num1 = num1;
        return this;
    }

    public Double getNum2() {
        return num2;
    }

    public CalculatorDTO setNum2(Double num2) {
        this.num2 = num2;
        return this;
    }

    public Double getNum3() {
        return num3;
    }

    public CalculatorDTO setNum3(Double num3) {
        this.num3 = num3;
        return this;
    }

    public Double getNum4() {
        return num4;
    }

    public CalculatorDTO setNum4(Double num4) {
        this.num4 = num4;
        return this;
    }
}
