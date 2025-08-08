package com.itwill03.포함.dvd;


public class Dvd {
	/*
	 * - 캡슐화하세요
	 * - 생성자를 정의하세요
	 * 
	 * <<속성>>
	  번호
	  타이틀
	  쟝르
	 */
	private int dvdNo;
	private String dvdName;
	private String genre;
	
	public Dvd() {
	
	}

	public Dvd(int dvdNo, String dvdName, String genre) {
		this.dvdNo = dvdNo;
		this.dvdName = dvdName;
		this.genre = genre;
	}
	 /* 
	 * <<기능>>
	 *   Dvd정보출력
	 *   
	 */
public void print() {
	System.out.println(this.dvdNo+"\t"+this.dvdName+"\t"+this.genre);
}

public int getDvdNo() {
	return dvdNo;
}

public void setDvdNo(int dvdNo) {
	this.dvdNo = dvdNo;
}

public String getDvdName() {
	return dvdName;
}

public void setDvdName(String dvdName) {
	this.dvdName = dvdName;
}

public String getGenre() {
	return genre;
}

public void setGenre(String genre) {
	this.genre = genre;
}	

	
	
}