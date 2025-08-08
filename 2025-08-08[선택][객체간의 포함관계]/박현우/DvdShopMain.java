package com.itwill03.포함;


public class DvdShopMain {

	public static void main(String[] args) {
		/*
		 * 회원객체생성
		 */
		DvdMember mb1 = new DvdMember(1234, "박현우", "010-7176-0282", null);
		/*
		 * Dvd객체생성
		 */
		Dvd dva1 = new Dvd(50225, "레드", "액션");
		/*
		 * 회원이Dvd을 대여
		 * 
		 * Dvd객체참조변수를 회원의 멤버변수에대입
		 */
		mb1.setRentDvd(dva1);
		/*
		 * 회원정보출력(회원이빌린Dvd정보출력)
		 */
		mb1.print();
		
	}

}