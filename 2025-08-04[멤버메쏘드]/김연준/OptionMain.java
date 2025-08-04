package com.itwill01.method;

public class OptionMain {

	public static void main(String[] args) {
		Option data1 = new Option();
		Option data2 = new Option();

		data1.data(180, 78, 'M', "Tomas", 37, "PT");
		data2.data(170, 50, 'F', "Alice", 26, "요가");
		
		data1.headerPrint();
		data1.print();
		data2.print();

	}

}