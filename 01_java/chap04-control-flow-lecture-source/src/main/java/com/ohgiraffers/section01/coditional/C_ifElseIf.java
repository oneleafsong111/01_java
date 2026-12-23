package com.ohgiraffers.section01.coditional;

import java.util.Scanner;

public class C_ifElseIf {

    public void testIfElseIfStatement(){
        Scanner sc = new Scanner(System.in);
        System.out.print("학생 이름 : ");
        String name = sc.nextLine();

        System.out.print("학생 성적 : ");
        int score = sc.nextInt();

        String grade = ""; // 비어있는 문자열 선언, 여기에 등급 저장할 예정

        if(score >= 90){
            grade = "A";
        }else if(score >= 80) {
            grade = "B";
        }else if(score >= 70) {
            grade = "C";
        }else if (score >= 60){
            grade = "D";
        }else{
            grade = "F";
        }

        System.out.println("name = " + name);
        System.out.println("name = " + name);
        System.out.println("name = " + name);

    }


}
