package com.itwill02.constructor;

public class StudentConstructorMain {

	public static void main(String[] args) {
		/*
		 * 학생객체생성(3명) - 1명은 기본생성자사용 학생객체기본데이타(번호, 이름, 국어, 영어, 수학) 입력메쏘드호출 - 2명은 인자5개
		 * 생성자사용
		 */
		Student std1 = new Student();
		std1.setStudentData(1, "김경호", 42, 56, 78);
		Student std2 = new Student(2, "김경수", 45, 53, 76);
		Student std3 = new Student(3, "김경우", 48, 52, 70);

		/*
		 * 학생총점계산 메쏘드 호출(3명) 학생평균계산 메쏘드 호출(3명) 학생평점계산 메쏘드 호출(3명)
		 */
		std1.calculateTotal();
		std2.calculateTotal();
		std3.calculateTotal();

		std1.calculateAvg();
		std2.calculateAvg();
		std3.calculateAvg();

		std1.calculateGrade();
		std2.calculateGrade();
		std3.calculateGrade();

		/*
		 * 학생데이타 출력메쏘드 호출(3명)
		 */
		Student.headerPrint();
		std1.print();
		std2.print();
		std3.print();
		System.out.println();
		/*
		 * 학생 student1 의 이름변경메쏘드호출후 student1학생객체출력
		 * 학생 student1 의 총점데이타 반환받은후 메인블록에서출력 학생
		 * student1 의 학점데이타 반환받은후 메인블록에서출력
		 */
		std1.setName("김경민");
		Student.headerPrint();
		std1.print();
		System.out.println();
		System.out.println(">>학생1의 총점 데이터: " + std1.getTot());
		System.out.println(">>학생1의 학점 데이터: " + std1.getGrade());

	}

}