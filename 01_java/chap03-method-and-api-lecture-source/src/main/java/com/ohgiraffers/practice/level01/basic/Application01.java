package com.ohgiraffers.practice.level01.basic;

public class Application01 {
    public static void main(String[] args) {
      Calculator calculator = new Calculator();
      calculator.checkMetod();


      int plus = calculator.sumTwoNumber(10,20);
      int minus = calculator.sumTwoNumber(10,5);
      int mult = calculator.multiTwoNumber(10,5);
      int divi = calculator.divideTwoNumber(10,5);

        System.out.println();
        System.out.println("10과 20의 합: " + plus);
        System.out.println("10과 5의 차: " + minus);
        System.out.println("10과 20의 곱: " + mult);
        System.out.println("10과 20의 나눈 후 몫: " + divi);
    }

}
