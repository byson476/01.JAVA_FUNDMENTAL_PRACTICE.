package com.itwill01.method;

public class Delivery {
	private long num;
	private int pnum;
	private String ad;
	private int day;
	private int time;
	private int mo;	
	private int me;
	
	public void print() {
		System.out.println("주문 접수 번호 : " + num);
		System.out.println("주문 핸드폰 번호 : " + pnum);
		System.out.println("주문 집 주소 : " + ad);
		System.out.println("주문 날짜 : " + day);
		System.out.println("주문 시간 : " + time);
		System.out.println("주문 가격 : " + mo);
		System.out.printf("메뉴 번호 : %04d" ,me);
	}
	
	
	/*
	setter method
	*/
	public long getNum() {
		return num;
	}
	public void setNum(long num) {
		this.num = num;
	}
	public int getPnum() {
		return pnum;
	}
	public void setPnum(int pnum) {
		this.pnum = pnum;
	}
	public String getAd() {
		return ad;
	}
	public void setAd(String ad) {
		this.ad = ad;
	}
	public int getDay() {
		return day;
	}
	public void setDay(int day) {
		this.day = day;
	}
	public int getTime() {
		return time;
	}
	public void setTime(int time) {
		this.time = time;
	}
	public int getMo() {
		return mo;
	}
	public void setMo(int mo) {
		this.mo = mo;
	}

	public int getMe() {
		return me;
	}
	public void setMe(int me) {
		this.me = me;
	}
	
	
}
