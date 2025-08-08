package com.itwill03.포함;
/*
 * - 캡슐화하세요
 * - 생성자를 정의하세요
 * 
 * <<속성>>
 *  책번호
 *  책제목
 *  책분류
 *  책설명
 * 
 * <<기능>>
 *   책정보출력
 *   
 */


public class Book {
	//캡슐화하세요.
	private int no;
	private String title;
	private String genre;
	private String detail;
	
	//생성자를 정의하세요.
	public Book() {
		
	}
	/*
	 *  책번호
	 *  책제목
 	 *  책분류
 	 *  책설명
	 */
	public Book(int no, String title, String genre, String detail) {
		this.no = no;
		this.title = title;
		this.genre = genre;
		this.detail = detail;
	}
	//책정보출력
	public void print() {
		System.out.println("책번호 : "+this.no);
		System.out.println("책제목 : "+this.title);
		System.out.println("책분류 : "+this.genre);
		System.out.println("책설명 : "+this.detail);
	}
	public String toString() {
		return  getClass().getName() + '@' + Integer.toHexString(hashCode());
		 		
	}
	
	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	

	
	
	
}
