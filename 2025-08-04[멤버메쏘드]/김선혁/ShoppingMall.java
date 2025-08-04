package com.itwill01.method;

public class ShoppingMall {

	
	private String name;
	private int price;
	private int count;
	private int totalPrice;
	private double discount;
	
	
	
	//합계
	public void totalPrice() {
			this.totalPrice += (int) (price * (1-discount))*1;
	}
	
	//출력
	public void print() {
		System.out.printf("주문하신 \"%s\" 의 총액은 %d 입니다.",this.name, this.totalPrice);
	}


	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public int getTotalPrice() {
		return totalPrice;
	}
	
	
	public double getDiscount() {
		return discount;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}
	
	
	
}
