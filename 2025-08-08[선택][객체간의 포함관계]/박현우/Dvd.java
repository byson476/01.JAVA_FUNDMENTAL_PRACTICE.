package com.itwill03.포함;
/*
 * - 캡슐화하세요
 * - 생성자를 정의하세요
 * 
 * <<속성>>
  번호
  타이틀
  쟝르
 * 
 * <<기능>>
 *   Dvd정보출력
 *   
 */
public class Dvd {
	//캡슐화하세요
	private int no;
	private String title;
	private String genre;
	//생성자를 정의하세요
	Dvd() {

	}

	Dvd(int no, String title, String genre) {
		this.no = no;
		this.title = title;
		this.genre = genre;
	}
	// Dvd정보출력
	public void print() {
		System.out.println("번호 : "+this.no);
		System.out.println("제목 : "+this.title);
		System.out.println("장르 : "+this.genre);
	}
	public String toString() {
		return getClass().getName() + '@' + Integer.toHexString(hashCode());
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
