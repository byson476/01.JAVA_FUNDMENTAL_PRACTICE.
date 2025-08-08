package com.itwill03.포함.book;

public class BookArrayLibraryMain {
	public static void main(String[] args) {
		/*
		 * 책객체생성
		 */
		Book book1 = new Book(1, "혼공자", "교육", "혼자 자바를 공부하도록 도와주는 교육서1");
		Book book2 = new Book(2, "둘공자", "교육", "혼자 자바를 공부하도록 도와주는 교육서2");
		Book book3 = new Book(3, "셋공자", "교육", "혼자 자바를 공부하도록 도와주는 교육서3");
		Book book4 = new Book(4, "넷공자", "교육", "혼자 자바를 공부하도록 도와주는 교육서4");
		/*
		 * 회원객체생성
		 */
		BookArrayMember bookMember1 = new BookArrayMember(1, "김선혁", "010-1234-5678");
		/*
		 * 회원이 책들 대여
		 * 
		 * 책객체참조변수를 회원의 멤버변수에대입
		 */
		bookMember1.rentBooks(book1);
		bookMember1.rentBooks(book2);
		bookMember1.rentBooks(book3);
		/*
		 * 회원정보출력(회원정보와 회원이 빌린책들 정보출력)
		 */
		bookMember1.print();
		
	}
}