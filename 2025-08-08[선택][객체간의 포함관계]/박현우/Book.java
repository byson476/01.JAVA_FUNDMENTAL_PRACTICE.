package com.itwill03.포함;

public class Book {
	private int no;
	private String title;
	private String genre;
	private String detail;
	
	
	public Book() {
		
	}
	
	public Book(int no, String title, String genre, String detail) {
		this.no = no;
		this.title = title;
		this.genre = genre;
		this.detail = detail;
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

	public void print() {
		System.out.println("번호 : "+this.no);
		System.out.println("타이틀 : "+this.title);
		System.out.println("장르 : "+this.genre);
		System.out.println("디테일 : "+this.detail);
	}
	public String toString() {
		return getClass().getName();
	}
	
	
	
}
