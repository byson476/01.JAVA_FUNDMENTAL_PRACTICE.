package com.itwill01.field;

public class StudentMemberFieldMain {

	public static void main(String[] args) {
		/*
		 * 학생객체 2명생성
		 */
		
		Student st1 = new Student();
		Student st2 = new Student();
		
		/*
		 * 학생객체의 기본데이타(번호,이름,국어,영어,수학)대입(2명)
		 */
		
		st1.no = 1;
		st1.name = "고양이";
		st1.kor = 85;
		st1.eng = 75;
		st1.mat = 95;
		
		st2.no = 2;
		st2.name = "강아지";
		st2.kor = 80;
		st2.eng = 70;
		st2.mat = 85;
		
		/*
		 * 학생의 기본데이타를사용해서 총점,평균,평점 계산후 대입(2명)
		 */

		st1.tot = st1.kor + st1.eng + st1.mat;
		st2.tot = st2.kor + st2.eng + st2.mat;
		
		st1.avg = st1.tot / 3.0;
		st2.avg = st2.tot / 3.0;
		
		if(st1.avg >= 90 && st1.avg < 100) {
			st1.cla = 'A';
		}else if(st1.avg >= 80 && st1.avg < 90) {
			st1.cla = 'B';
		}else if(st1.avg >= 70 && st1.avg < 80) {
			st1.cla = 'C';
		}else if(st1.avg >= 60 && st1.avg < 70) {
			st1.cla = 'D';
		}else {
			st1.cla = 'F';
		}
		
		if(st2.avg >= 90 && st2.avg < 100) {
			st2.cla = 'A';
		}else if(st2.avg >= 80 && st2.avg < 90) {
			st2.cla = 'B';
		}else if(st2.avg >= 70 && st2.avg < 80) {
			st2.cla = 'C';
		}else if(st2.avg >= 60 && st2.avg < 70) {
			st2.cla = 'D';
		}else {
			st2.cla = 'F';
		}
		
		
		/*
		 * 학생 데이타를 출력 2명
		 */
		/*
		- 출력포맷
 		- 평균은 소수점이하 첫째자리까지출력(반올림)
 		- 석차는 구하지마세요
		--------------학생 성적출력-------------------
		학번  이름   국어 영어 수학 총점 평균 평점 석차
		-----------------------------------------------
		 1   김경호   42   56   78   334  34.8  A   3  
		 2   김경수   45   53   76   334  34.8  A   2  
		-----------------------------------------------
		*/
		System.out.printf("--------------학생 성적출력-------------------%n");
			System.out.printf("%s %3s %3s %s %s %s %s %s %s%n","학번","이름","국어", "영어","수학","총점","평균","평점","석차");
			System.out.printf("-----------------------------------------------%n");
			System.out.printf("%3d %4s %4d %4d %4d %4d %4.1f %3c %4d%n",st1.no,st1.name, st1.kor,st1.eng,st1.mat,st1.tot,st1.avg,st1.cla,0 );
			System.out.printf("%3d %4s %4d %4d %4d %4d %4.1f %3c %4d%n",st2.no,st2.name, st2.kor,st2.eng,st2.mat,st2.tot,st2.avg,st2.cla,0 );
	}

}