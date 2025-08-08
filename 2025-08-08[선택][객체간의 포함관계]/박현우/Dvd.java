package com.itwill03.포함;

public class Dvd {
	private int no;
	private String title;
	private String genre;

	Dvd() {

	}

	Dvd(int no, String title, String genre) {
		this.no = no;
		this.title = title;
		this.genre = genre;
	}

	public void print() {
		System.out.println("번호 : "+this.no);
		System.out.println("타이틀 : "+this.title);
		System.out.println("장르 : "+this.genre);
	}
	public String toString() {
		return getClass().getName();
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
	
	
}
