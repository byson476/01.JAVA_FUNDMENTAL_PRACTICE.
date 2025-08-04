package com.itwill01.method;

public class Option2 {
	String no;
	String phone;
	String address;
	int date;
	int time;
	int price;
	int menu;

	public void order(String no, String phone, String address, int date, int time, int price, int menu) {
		this.no = no;
		this.phone = phone;
		this.address = address;
		this.date = date;
		this.time = time;
		this.price = price;
		this.menu = menu;

	}
	public void print() {
		System.out.println("주문 접수 번호 : "+this.no);
		System.out.println("주문 핸드폰 번호 : "+this.phone);
		System.out.println("주문 집 주소 : "+this.address);
		System.out.println("주문 날짜 : "+this.date);
		System.out.println("주문 시간 : "+this.time);
		System.out.println("주문 가격 : "+this.price);
		System.out.println("메뉴 번호 : "+this.menu);
	}

}
