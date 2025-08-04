package com.itwill01.method;

public class OrderMain {

	public static void main(String[] args) {
		
		Order order1 = new Order();
		
		order1.setOrderNo(202011020003L);
		order1.setPhoneNum("010-2345-0001");
		order1.setOrderAddress("서울시 강남구 역삼동 111-333");
		order1.setOrderDate("2020-11-02");
		order1.setOrderTime("13: 02 : 58");
		order1.setOrderPrice(35000);
		order1.setMenuNo(3);
		
		order1.print();
	}
}
