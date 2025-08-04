package com.itwill01.method;

public class Option {
	int height;
	int weight;
	char gender;
	String name;
	int age;
	String job;

	public void data(int height, int weight, char gender, String name, int age, String job) {
		this.height = height;
		this.weight = weight;
		this.gender=gender;
		this.name = name;
		this.age = age;
		this.job = job;
	}

	public void headerPrint() {
		System.out.printf("-----------------------------------------------%n");
		System.out.printf("%s %3s %3s %3s %s %s\n", "키", "체중", "성별", "이름", "나이", "담당");
		System.out.printf("-----------------------------------------------%n");
	}

	public void print() {
		System.out.printf("%3d %3d %4c %8s %2d %3s\n", this.height, this.weight, this.gender, this.name, this.age, this.job);
	}

}
