package com.itwill05.service.collection.student;

import java.util.Comparator;

public class StudentTotalAscendingComparator implements Comparator<Student>{

	@Override
	public int compare(Student student1, Student student2) {
		// TODO Auto-generated method stub
		return student1.getTot() - student2.getTot();
	}





}
