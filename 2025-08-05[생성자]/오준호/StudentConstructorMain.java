package com.itwill02.constructor;

public class StudentConstructorMain {
	public static void main(String[] args) {
		/*
		 학생객체생성(3명)
		  - 1명은 기본생성자사용
			  학생객체기본데이타(번호, 이름, 국어, 영어, 수학) 입력메쏘드호출
		  - 2명은 인자5개 생성자사용
		 */
		
		// 1명은 기본생성자 사용
		Student student1 = new Student();
		student1.setStudentData(1, "홍길동", 90, 85, 88);
		
		// 2명은 인자 5개 생성자 사용
		Student student2 = new Student(2, "이순신", 95, 92, 90);
		Student student3 = new Student(3, "강감찬", 78, 82, 85);
		
		/*
		 학생총점계산 메쏘드 호출(3명)
		 학생평균계산 메쏘드 호출(3명)
		 학생평점계산 메쏘드 호출(3명)
		 */
		
		// 총점 계산
		student1.calculateTotal();
		student2.calculateTotal();
		student3.calculateTotal();
		
		// 평균 계산
		student1.calculateAvg();
		student2.calculateAvg();
		student3.calculateAvg();
		
		// 평점 계산
		student1.calculateGrade();
		student2.calculateGrade();
		student3.calculateGrade();
		
		// 석차 설정 
		student1.setRank(2);
		student2.setRank(1);
		student3.setRank(3);
		
		/*
		 * 학생데이타 출력메쏘드 호출(3명)
		 */
		student1.headerPrint();
		student1.print();
		student2.print();
		student3.print();
		
		System.out.println();
		
		/*
		 * 학생 student1 의 이름변경한후(이름변경메쏘드호출후) student1학생객체출력
		 * 학생 student1 의 총점데이타 반환받은후 메인블록에서출력
		 * 학생 student1 의 학점데이타 반환받은후 메인블록에서출력
		 */
		
		// student1의 이름 변경
		student1.setName("오준호");
		student1.headerPrint();
		student1.print();
		
		System.out.println();
		
		// student1의 총점 데이터 반환받아서 출력
		int student1Total = student1.getTot();
		System.out.println("student1의 총점: " + student1Total);
		
		// student1의 학점 데이터 반환받아서 출력
		char student1Grade = student1.getGrade();
		System.out.println("student1의 학점: " + student1Grade);
	}
}