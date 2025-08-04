package com.itwill01.method;

public class DeliveryMain {
	public static void main(String[] args) {
		Delivery delivery = new Delivery();
		
		delivery.setNum(202011020003l);
		delivery.setPnum(01023450001);
		delivery.setAd("서울시 강남구 역삼동 111-333");
		delivery.setDay(20201102);
		delivery.setTime(130258);
		delivery.setMo(35000);
		delivery.setMe(0003);
		
		delivery.print();
	}
}
