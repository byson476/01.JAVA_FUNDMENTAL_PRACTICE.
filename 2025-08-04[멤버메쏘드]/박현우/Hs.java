package com.itwill01.method;
 /*
  * 헬스장 강사

키가 180 이고 몸무게가 78 킬로인 남성, 이름은 Tomas 이고 나이는 37세이며 PT담당 입니다.
키가 170 이고 몸무게가 50 킬로인 여성, 이름은 Alice 이고 나이는 26세이며 요가담당 입니다.
  */
public class Hs {
	private int m;
	private double kg;
	private String sex;
	private String name;
	private int age;
	private String pic;
	
	public void impor(int m,double kg,String sex,String name,int age,String pic ) {
		this.m = m;
		this.kg=kg;
		this.sex=sex;
		this.name=name;
		this.age=age;
		this.pic=pic;
	}
	public void agedd(int agedd) {
		this.age -= agedd;
	}
	
	public void print() {
		System.out.printf("키가 %3d 이고 몸무게가 %3.1f 킬로인 %3s, 이름은 %5s 이고 나이는 %2d 세이며 %2s 담당 입니다. \n",this.m ,this.kg,this.sex,this.name,this.age,this.pic);
	}
	
	
}
