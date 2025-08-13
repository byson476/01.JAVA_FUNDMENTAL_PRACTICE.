package com.itwill05;

public class BMain {
    public static void main(String[] args) {
        // B객체생성
        B b = new B();
        
        // B객체멤버변수2개(x,y)에 값대입
        b.x = 10;
        b.y = 20;
        
        // B객체멤버변수2개의 값출력
        System.out.println("x 값: " + b.x);
        System.out.println("y 값: " + b.y);
        
        // B객체멤버메소드2개호출(m1,m2)
        b.m1();
        b.m2();
    }
}
