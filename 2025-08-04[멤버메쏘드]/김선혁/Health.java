package com.itwill01.method;

public class Health {

	
	private int height;
	private int weight;
	private char gender;
	private String name;
	private int age;
	private String major;
	
	public void insertInformation(int height, int weight, char gender,
			String name, int age, String major) {
		this.height = height;
		this.weight = weight;
		this.gender = gender;
		this.name = name;
		this.age = age;
		this.major = major;
	}
	public void print() {
		System.out.printf("키가 %d 이고 몸무게가 %d 킬로인 %c자이며, 이름은 %s 이고"
				+ "나이는 %d 이며 %s 담당 입니다.",this.height,this.weight,this.gender,this.name,
				this.age,this.major);
		System.out.println();
	}

	
	
	
	
}
