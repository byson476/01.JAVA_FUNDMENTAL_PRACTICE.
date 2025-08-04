package com.itwill01.method;

public class Option2Main {

	public static void main(String[] args) {
		Option2 order1=new Option2();
		
		order1.order("202011020003", "01023450001", "서울시 강남구 역삼동 111-333", 20201102, 130258, 35000, 0003);
		
		order1.print();

	}

}
