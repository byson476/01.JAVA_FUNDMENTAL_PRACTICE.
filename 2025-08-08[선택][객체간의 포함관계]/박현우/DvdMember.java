package com.itwill03.포함;

public class DvdMember {
	private int no;
	private String name;
	private String phoneNum;
	private Dvd rentDvd;

	DvdMember() {

	}

	DvdMember(int no, String name, String phoneNum, Dvd rentDvd) {
		this.no = no;
		this.name = name;
		this.phoneNum = phoneNum;
		this.rentDvd = rentDvd;
	}
	
	public void print() {
		System.out.println("번호 : "+this.no);
		System.out.println("이름 : "+this.name);
		System.out.println("핸드폰번호 : "+this.phoneNum);
		this.rentDvd.print();
		
	}
	public String toString() {
		return getClass().getName();
	}
	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNum() {
		return phoneNum;
	}

	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	public Dvd getRentDvd() {
		return rentDvd;
	}

	public void setRentDvd(Dvd rentDvd) {
		this.rentDvd = rentDvd;
	}

}
