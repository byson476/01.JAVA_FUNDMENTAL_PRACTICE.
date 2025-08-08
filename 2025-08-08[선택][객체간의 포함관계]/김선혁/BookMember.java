package com.itwill03.포함.book;


public class BookMember {
	/*
	- 캡슐화
	
	<<속성>>
	 회원번호
	 회원이름
	 전화번호
	 빌린책
	*/
	private int memberNo;
	private String memberName;
	private String phoneNo;
	private Book rentBook;
	
	public BookMember() {
	
	}

	
	
	public BookMember(int memberNo, String memberName, String phoneNo) {
		this.memberNo = memberNo;
		this.memberName = memberName;
		this.phoneNo = phoneNo;
	}



	public BookMember(int memberNo, String memberName, String phoneNo, Book rentBook) {
		this.memberNo = memberNo;
		this.memberName = memberName;
		this.phoneNo = phoneNo;
		this.rentBook = rentBook;
	}
	
	/*
	<<기능>>
	  회원정보출력 
	 */
	public void print() {
		System.out.print(this.memberNo+"\t"+this.memberName+"\t"+this.phoneNo+"\n");
		System.out.println("--------------------------대여한 책 목록------------------------------------");
		this.rentBook.print();
		System.out.println();
		System.out.println("--------------------------------------------------------------------------------");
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

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public Book getRentBook() {
		return rentBook;
	}

	public void setRentBook(Book rentBook) {
		this.rentBook = rentBook;
	}
	

	
	
	
	
	
}