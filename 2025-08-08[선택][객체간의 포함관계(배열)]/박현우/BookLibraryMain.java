package com.itwill03.포함.배열;

public class BookLibraryMain {
	public static void main(String[] args) {
		/*
		 * 회원객체생성
		 */
		BookMember bookMember= new BookMember(12454, "박현우", "010-7176-0282", null);

		/*
		 * 책객체들생성
		 */
		Book[] book = new Book[2];
		book[0] = new Book(46372, "책제목1", "문학", "좋은책1");
		book[1] = new Book(46372, "책제목2", "문학", "좋은책2");
		
		/*
		 * 회원이 책들 대여
		 * 
		 * 책객체들 참조변수를 회원의 멤버변수에대입
		 */
		bookMember.setBooks(book);
		/*
		 * 회원정보출력(회원정보와 회원이빌린들책정보출력)
		 */
		
		bookMember.print();
		
		
	}
}