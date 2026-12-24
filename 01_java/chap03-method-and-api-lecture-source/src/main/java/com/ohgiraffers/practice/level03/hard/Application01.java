package com.ohgiraffers.practice.level03.hard;

import java.util.Scanner;

public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫번째 정수 :");
        int num1 = sc.nextInt();
                sc.nextLine();

        System.out.print("두번째 정수 :");
        int num2 = sc.nextInt();
        sc.nextLine();

        System.out.print("연산 기호(+, -, *, / ) : ");
        String op = sc.next();

        int result = 0;

        if (op.equals("+")) {
            result = num1 + num2;
        } else if (op.equals("-")) {
            result = num1 - num2;
        } else if (op.equals("*")) {
            result = num1 * num2;
        } else if (op.equals("/")) {
            if (num2 == 0) {
                System.out.println("0으로 나눌 수 없습니다.");
                return;
            }
            result = num1 / num2;
        } else{
            System.out.println("지원하지 않는 연산입니다.");
            return;
        }
        System.out.println(num1 + " " + op + num2 + " = " + result);
    }
}
