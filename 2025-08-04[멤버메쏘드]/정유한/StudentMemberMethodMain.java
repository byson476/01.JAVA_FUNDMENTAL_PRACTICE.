package com.itwill01.method;



public class StudentMemberMethodMain {

	public static void main(String[] args) {
		/*
		학생객체생성(3명)
		*/
		
		Student stu1 = new Student();
		Student stu2 = new Student();
		Student stu3 = new Student();
		
		/*
		 학생객체기본데이타(번호, 이름, 국어, 영어, 수학) 대입메쏘드호출(3명)
		 */
		
		stu1.method1();
		stu2.method2();
		stu3.method3();

		/*
		 학생총점,평균,평점 계산 메쏘드 호출(3명)
		 */
		stu1.tot();
		stu2.tot();
		stu3.tot();
		
		stu1.avg();
		stu2.avg();
		stu3.avg();
		
	
		
		/*
		 * 학생데이타 출력메쏘드 호출(3명)
		 */
		
		stu1.grade();
		stu2.grade();
		stu3.grade();

		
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
		
		System.out.println("--------------학생 성적출력-------------------");
		System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
		System.out.println("-----------------------------------------------");
		System.out.printf("%d %6s %4d %4d %4d %4d %5.1f %3s\n", stu1.no, stu1.name, stu1.kor, stu1.eng, stu1.math, stu1.tot, stu1.avg, stu1.grade);
		System.out.printf("%d %6s %4d %4d %4d %4d %5.1f %3s\n", stu2.no, stu2.name, stu2.kor, stu2.eng, stu2.math, stu2.tot, stu2.avg, stu2.grade);
		System.out.printf("%d %6s %4d %4d %4d %4d %5.1f %3s\n", stu3.no, stu3.name, stu3.kor, stu3.eng, stu3.math, stu3.tot, stu3.avg, stu3.grade);
		
	}

}