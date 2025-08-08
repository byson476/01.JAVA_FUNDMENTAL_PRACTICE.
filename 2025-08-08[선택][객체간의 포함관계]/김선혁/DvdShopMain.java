package com.itwill03.포함.dvd;


public class DvdShopMain {

	public static void main(String[] args) {
		/*
		 * 회원객체생성
		 */
		DvdMember dvdMember = new DvdMember(1, "김선혁", "010-1234-5678");
		/*
		 * Dvd객체생성
		 */
		Dvd dvd1 = new Dvd(1, "자바 교육용 dvd", "교육");
		/*
		 * 회원이Dvd을 대여
		 * 
		 * Dvd객체참조변수를 회원의 멤버변수에대입
		 */
		dvdMember.setRentDvd(dvd1);
		
		/*
		 * 회원정보출력(회원이빌린Dvd정보출력)
		 */
		dvdMember.print();
		
	}

}