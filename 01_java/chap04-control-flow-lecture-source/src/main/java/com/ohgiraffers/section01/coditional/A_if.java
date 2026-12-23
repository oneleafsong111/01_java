package com.ohgiraffers.section01.coditional;

import java.util.Scanner;

public class A_if {
    /* if 문
     *
     * [작성법]
     * if(조건식){
     *   조건식이 true일 경우 수행할 코드;
     * }
     *
     * */

    /**
     * if 단독 사용 흐름 확인
     */
    public void testSimpleIfStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        if (input % 2 == 0) { // 2의 배수 == 짝수면 if문 수행
            System.out.println("입력하신 정수는 짝수입니다.");

        }
        System.out.println("프로그램을 종료합니다. ");

    }

    /**
     * 중첩 if문
     */
    public void testNestedIfStatemient() {

        Scanner sc = new Scanner(System.in);

        System.out.println("정수 하나 입력 : ");
        int input = sc.nextInt();

        // 양의 정수인지 확인
        if (input > 0) { // 양의 정수인지 확인

            if (input % 2 == 1) { //홀수인지 확인
                System.out.println("홀수 입니다.");
            }


        }
    }
}