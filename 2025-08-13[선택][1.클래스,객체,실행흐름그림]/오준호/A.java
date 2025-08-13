package com.itwill05;

public class A {
    // 멤버변수 2개 선언
    private int number;
    private String text;
    
    // 기본 생성자
    public A() {
        this.number = 0;
        this.text = "";
    }
    
    // getter와 setter 메서드
    public int getNumber() {
        return number;
    }
    
    public void setNumber(int number) {
        this.number = number;
    }
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text;
    }
}