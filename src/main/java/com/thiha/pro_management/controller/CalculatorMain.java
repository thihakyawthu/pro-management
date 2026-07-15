package com.thiha.pro_management.controller;

public class CalculatorMain {

    public static void main(String[] args){
        CalculatorController cc = new CalculatorController();
        Double result = cc.add(4.8, 9.2);
        System.out.println(result);
    }
}
