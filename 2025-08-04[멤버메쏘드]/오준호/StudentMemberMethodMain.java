package com.itwill01.method;

public class StudentMemberMethodMain {

	public static void main(String[] args) {
		/*
		학생객체생성(3명)
		*/
		Student student1 = new Student();
		Student student2 = new Student();
		Student student3 = new Student();
		
		/*
		 학생객체기본데이타(번호, 이름, 국어, 영어, 수학) 대입메쏘드호출(3명)
		 */
		student1.setBasicData(1, "김경호", 89, 95, 78);
		student2.setBasicData(2, "김경수", 78, 88, 92);
		student3.setBasicData(3, "김경우", 95, 82, 87);
		
		/*
		 학생총점,평균,평점 계산 메쏘드 호출(3명)
		 */
		student1.calculateTotal();
		student1.calculateAverage();
		student1.calculateGrade();
		student1.rank = 3; 
		
		student2.calculateTotal();
		student2.calculateAverage();
		student2.calculateGrade();
		student2.rank = 2;
		
		student3.calculateTotal();
		student3.calculateAverage();
		student3.calculateGrade();
		student3.rank = 1;
		
		/*
		 * 학생데이타 출력메쏘드 호출(3명)
		 */
		System.out.println("------------------------학생 성적출력--------------------------");
		System.out.println("학번  이름      국어  영어  수학  총점  평균  평점  석차");
		System.out.println("---------------------------------------------------------------");
		
		student1.print();
		student2.print();
		student3.print();
		
		System.out.println("--------------------------------------------------------------");
		
		/*
		- 출력포맷
 		- 평균은 소수점이하 첫째자리까지출력(반올림)
 		- 석차는 구하지마세요
		--------------학생 성적출력-------------------
		학번  이름   국어 영어 수학 총점 평균 평점 석차
		-----------------------------------------------
		 1   김경호   42   56   78   334  34.8  A   3  
		 2   김경수   45   53   76   334  34.8  A   2
   		 3   김경우   45   53   76   334  34.8  A   2  
		-----------------------------------------------
		*/
	}
}