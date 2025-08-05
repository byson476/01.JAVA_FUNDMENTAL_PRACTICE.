package com.itwill01.method;

/*
  #### 성적처리를 위한 필요한 학생객체를 만들기 위한 클래스
 */
public class Student {

	/*
	 * << 속성(멤버변수)   >> 번호 이름 국어 영어 수학 총점 평균 평점 석차
	 * << 기능(멤버메쏘드) >> 기본데이타입력,총점계산,평균계산,평점계산, 출력
	 */

	// 멤버변수 선언
	int no;
	String name;
	int kor;
	int eng;
	int math;
	int tot;
	double avg;
	char grade;
	int rank;
	
	// 멤버메쏘드 선언
	/*
	 * 기본데이타(번호,이름,국어,영어,수학)멤버변수에대입하는메쏘드
	 */

	public void method1() {
		no = 1;
		name = "고양이";
		kor = 85;
		eng = 75;
		math = 90;
		
		return;
	}
	
	public void method2() {
		no = 2;
		name = "강아지";
		kor = 85;
		eng = 75;
		math = 85;
		
		return;
	}
	
	public void method3() {
		no = 3;
		name = "다람쥐";
		kor = 80;
		eng = 70;
		math = 90;
		
		return;
	}
	
	/*
	 * 총점계산메쏘드
	 */
	
	public void tot() {
		tot = kor + eng + math;
		
		return;
	}
	
	/*
	 * 평균계산메쏘드
	 */
	
	public void avg() {
		avg = tot / 3.0;
		
		return;
	}
	
	/*
	 * 평점계산메쏘드
	 */
	public void grade() {
		if(avg >= 90 && avg < 100) {
			grade = 'A';
		}else if(avg >= 80 && avg < 90) {
			grade = 'B';
		}else if(avg >= 70 && avg < 80) {
			grade = 'C';
		}else if(avg >= 80 && avg < 70) {
			grade = 'D';
		}else {
			grade = 'F';
		}
		
		return;
	}
	
	
	/*
	 * 출력메쏘드
	 */

	public void printStudentInfo() {
		System.out.printf("%2d  %-4s %4d %4d %4d %4d %5.1f  %c\n", no, name, kor, eng, math, tot, avg, grade);
	}
	
	

}
