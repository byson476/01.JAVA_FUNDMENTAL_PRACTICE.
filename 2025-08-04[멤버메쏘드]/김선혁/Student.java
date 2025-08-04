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
	
	/*
	 * 기본데이타(번호,이름,국어,영어,수학)멤버변수에대입하는메쏘드
	 */
	public void memberMethod(int no, String name, int kor,
			int eng, int math) {
		this.no = no;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}

	/*
	 * 총점계산메쏘드
	 */
	public void calculateTot() {
		this.tot = this.kor+this.eng+this.math;
	}
	/*
	 * 평균계산메쏘드
	 */
	public void calculateAvg() {
		this.avg = this.tot/3.0;
	}
	/*
	 * 평점계산메쏘드
	 */
	public void calculateGrade() {
		if(this.avg>= 50) {
			this.grade = 'A';
		}else if(this.avg >= 40) {
			this.grade = 'B';
		}else if(this.avg >= 30) {
			this.grade = 'C';
		}else if (this.avg>= 20) {
			this.grade = 'D';
		}else {
			this.grade = 'F';
		}
	}

	/*
	 * 출력메쏘드
	 */
public void headerPrint() {
	System.out.println("--------------학생 성적출력-------------------");
	System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
	System.out.println("-----------------------------------------------");
}

public void print() {
	System.out.printf("%d %9s %d %3d %4d %7d %6.1f %s\n ",this.no, this.name, this.kor,
			this.eng,this.math,this.tot,this.avg,this.grade);
	System.out.println("-----------------------------------------------");
}
	
}