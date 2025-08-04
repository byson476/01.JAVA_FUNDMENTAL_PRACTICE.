package com.itwill01.method;

public class HealthMain {

	public static void main(String[] args) {

		Health health1 = new Health();
		Health health2 = new Health();

		health1.insertInformation(180, 78, '남', "Tomas", 37, "PT");
		health2.insertInformation(170, 50, '여', "Alice", 26, "Yoga");
		
		health1.print();
		health2.print();
	}
}
