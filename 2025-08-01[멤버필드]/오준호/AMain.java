package com.itwill01.field;

public class AMain {
    
    public static void main(String[] args) {
        /*
         * A객체생성
         */
        A a = new A();
        
        /*
         * A객체멤버변수에 값대입
         */
        a.Apple = "사과";
        a.Orange = "오렌지";
        
        /*
         * A객체멤버변수의 값출력
         */
        System.out.println("Apple: " + a.Apple);
        System.out.println("Orange: " + a.Orange);
    }
}