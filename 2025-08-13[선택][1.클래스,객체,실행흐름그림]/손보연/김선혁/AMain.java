package com.itwill99.review;

public class AMain {

	
	public static void main(String[] args) {
		
		A a = new A();
		
		a.setPrice(5);
		a.setProduct("computer");
		
		System.out.println(a.getPrice());
		System.out.println(a.getProduct());
	}
}
