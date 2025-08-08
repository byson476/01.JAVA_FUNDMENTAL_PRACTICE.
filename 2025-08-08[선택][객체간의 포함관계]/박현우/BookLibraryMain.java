package com.itwill03.포함;

public class BookLibraryMain {
	public static void main(String[] args) {
		/*
		 * 회원객체생성
		 */
		BookMember bm1 = new BookMember(1234, "박현우", "010-7176-0282", null );
		/*
		 * 책객체생성
		 */
		Book bk1 = new Book(12025, "노인과바다", "소설", "노인이 참치 잡다가 상어가 참치 다 먹음");
		/*
		 * 회원이 책을 대여
		 * 
		 * 책객체참조변수를 회원의 멤버변수에대입
		 */
		
		bm1.setBook(bk1);
		
		/*
		 * 회원정보출력(회원정보와 회원이 빌린책들 정보출력)
		 */
		System.out.println("회원 정보와 회원이 빌린 책을 출력");
		bm1.print();
		
	}
}