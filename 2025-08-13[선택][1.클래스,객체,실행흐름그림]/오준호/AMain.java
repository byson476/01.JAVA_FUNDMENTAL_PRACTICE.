package com.itwill05;

public class AMain {
    public static void main(String[] args) {
        // A 객체 생성
        A aObject = new A();
        
        // A 객체 멤버변수에 값 대입
        aObject.setNumber(100);
        aObject.setText("안녕하세요!");
        
        
        // A 객체 멤버변수의 값 출력
        System.out.println("number 값: " + aObject.getNumber());
        System.out.println("text 값: " + aObject.getText());
    }
}
