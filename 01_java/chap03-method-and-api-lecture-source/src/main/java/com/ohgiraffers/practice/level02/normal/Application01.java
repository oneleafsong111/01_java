package com.ohgiraffers.practice.level02.normal;

public class Application01 {
    public static void main(String[] args) {
        RandomMaker randomMaker = new RandomMaker();

        System.out.println("1~100 난수 : " + randomMaker.generate());
        System.out.println("50~60 난수 : " + randomMaker.generateInRange(50,60));
    }
}
