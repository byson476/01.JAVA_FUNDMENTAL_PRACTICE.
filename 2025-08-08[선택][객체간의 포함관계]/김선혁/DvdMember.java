package com.itwill03.포함.dvd;


public class DvdMember {
	/*
	- 캡슐화
	<<속성>>
	회원번호
	회원이름
	전화번호
	빌린dvd
	 */
	private int memberNo;
	private String memberName;
	private String phoneNum;
	private Dvd rentDvd;//빌린dvd
	
	public DvdMember() {
	
	}

	public DvdMember(int memberNo, String memberName, String phoneNum) {
		this.memberNo = memberNo;
		this.memberName = memberName;
		this.phoneNum = phoneNum;
	}

	public DvdMember(int memberNo, String memberName, String phoneNum, Dvd rentDvd) {
		super();
		this.memberNo = memberNo;
		this.memberName = memberName;
		this.phoneNum = phoneNum;
		this.rentDvd = rentDvd;
	}
	
	/*
	<<기능>>
	  회원정보출력 
	 */
	public void print() {
		System.out.print(this.memberNo+"\t"+this.memberName+"\t"+this.phoneNum+"\n");
		System.out.println("-------------------------빌린 dvd -----------------------------");
		this.rentDvd.print();
		System.out.println("-------------------------------------------------------------------");
	}

	public int getMemberNo() {
		return memberNo;
	}

	public void setMemberNo(int memberNo) {
		this.memberNo = memberNo;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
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