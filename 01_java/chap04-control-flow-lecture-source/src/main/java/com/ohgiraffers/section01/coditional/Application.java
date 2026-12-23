    package com.ohgiraffers.section01.coditional;

    public class Application {
        /* 실행용 클래스
        *  - 실제 기능(예시)은 외부 클래스에 작성하고
        *    현재 클래스는 외부 클래스를 얻어와 실행
        * */

        public static void main(String[] args) {

            A_if a_if = new A_if();

            // a_if.testSimpleIfStatement();
            // a_if.testSimpleIfStatement();

            B_ifelse b_ifelse = new B_ifelse();
            //b_ifelse.testSimpleIfElseSatatement();
            //b_ifelse.testNestedIfElseStatement();
            //B_ifelse.testIfElseIfStatement();

            C_ifElseIf c_ifElse = new C_ifElseIf();
            //b_ifelse.testSimpleIfElseSatatement();
            //b_ifelse.testNestedIfElseStatement();
            //c_ifElse.testIfElseIfStatement();

            D_switch d_switch = new D_switch();
            //d_switch.tesrSimpleSwitchStatement();
            d_switch. improveSimpleSwitchStatement();

        }
    }
