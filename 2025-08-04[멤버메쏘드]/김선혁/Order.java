package com.itwill01.method;

public class Order {

	private Long orderNo;
	private String phoneNum;
	private String orderAddress;
	private String orderDate;
	private String orderTime;
	private int orderPrice;
	private int menuNo;
	
	//출력 메서드
	public void print() {
		System.out.println("주문 접수 번호: "+this.orderNo);
		System.out.println("주문 핸드폰 번호: "+this.phoneNum);
		System.out.println("주문 집 주소: "+this.orderAddress);
		System.out.println("주문 날짜: "+this.orderDate);
		System.out.println("주문 시간: "+this.orderTime);
		System.out.println("주문 가격: "+this.orderPrice);
		System.out.println("메뉴 번호: "+this.menuNo);
	}

	public void setOrderNo(Long orderNo) {
		this.orderNo = orderNo;
	}

	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	public void setOrderAddress(String orderAddress) {
		this.orderAddress = orderAddress;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public void setOrderTime(String orderTime) {
		this.orderTime = orderTime;
	}

	public void setOrderPrice(int orderPrice) {
		this.orderPrice = orderPrice;
	}

	public void setMenuNo(int menuNo) {
		this.menuNo = menuNo;
	}
	
	
	
	
}
