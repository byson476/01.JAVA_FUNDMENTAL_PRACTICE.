package com.itwill03.포함.book;

public class Book {
	/*
	 * - 캡슐화하세요
	 * - 생성자를 정의하세요
	 * 
	 * <<속성>>
	 *  책번호
	 *  책제목
	 *  책분류
	 *  책설명
	 */
	private int bookNo;
	private String bookName;
	private  String genre;
	private String detail;
	
	public Book() {

	}

	public Book(int bookNo, String bookName, String genre, String detail) {
		this.bookNo = bookNo;
		this.bookName = bookName;
		this.genre = genre;
		this.detail = detail;
	}
	/*
	 * <<기능>>
	 *   책정보출력
	 *   
	 */
public void print() {
	System.out.print(this.bookNo+"\t"+this.bookName+"\t"+this.genre+"\t"+this.detail);
}

public int getBookNo() {
	return bookNo;
}

public void setBookNo(int bookNo) {
	this.bookNo = bookNo;
}

public String getBookName() {
	return bookName;
}

public void setBookName(String bookName) {
	this.bookName = bookName;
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