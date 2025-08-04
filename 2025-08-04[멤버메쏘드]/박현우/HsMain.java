package com.itwill01.method;

public class HsMain {
	public static void main(String[] args) {
		Hs pp1 =new Hs();
		Hs pp2 =new Hs();
		Hs pp3 =new Hs();
		
		
		pp1.impor(180, 78, "남성"," Tomas", 37, "PT");
		pp2.impor(170, 50, "여성", "Alice", 26, "요가");
		pp3.impor(190, 100, "남성", "jin", 45, "요리");
		
		pp1.agedd(3);
		pp2.agedd(2);
		pp3.agedd(15);
		
		
		pp1.print();
		pp2.print();
		pp3.print();
	}
}
