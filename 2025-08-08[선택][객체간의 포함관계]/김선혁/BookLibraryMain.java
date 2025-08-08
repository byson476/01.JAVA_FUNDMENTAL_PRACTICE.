package com.itwill03.포함.book;

public class BookLibraryMain {
	public static void main(String[] args) {
		/*
		 * 책객체생성
		 */
		Book book1 = new Book(1, "혼공자", "교육", "혼자 자바를 공부하도록 도와주는 교육서");
		/*
		 * 회원객체생성
		 */
		BookMember bookMember1 = new BookMember(1, "김선혁", "010-1234-5678");
		/*
		 * 회원이 책들 대여
		 * 
		 * 책객체참조변수를 회원의 멤버변수에대입
		 */
		bookMember1.setRentBook(book1);
		
		/*
		 * 회원정보출력(회원정보와 회원이 빌린책들 정보출력)
		 */
		bookMember1.print();
		
	}
}