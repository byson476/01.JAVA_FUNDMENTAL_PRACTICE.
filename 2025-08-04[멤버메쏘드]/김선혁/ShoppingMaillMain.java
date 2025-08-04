package com.itwill01.method;

public class ShoppingMaillMain {

	public static void main(String[] args) {
		
		ShoppingMall item1 = new ShoppingMall();
		
	
		item1.setName("SSG 옥종 한단딸기 500g");
		item1.setPrice(21900);
		item1.setCount(1);
		item1.setDiscount(0.36);
		
		
		item1.totalPrice();
		item1.print();
		
	}
}
