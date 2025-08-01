package com.itwill01.field;

public class StudentMemberFieldMain {

	public static void main(String[] args) {
		/*
		 * 학생객체 2명생성
		 */
		Student st1, st2;
		
		/*
		 * 학생객체의 기본데이타(번호,이름,국어,영어,수학)대입(2명)
		 */
		st1 = new Student();
		st2 = new Student();
		
		st1.num=1;
		st2.num=2;
		st1.name="김경호";
		st2.name="김경수";
		st1.kor=42;
		st2.kor=45;
		st1.eng=56;
		st2.eng=53;
		st1.math=78;
		st2.math=76;
		
		
		
		
		
		/*
		 * 학생의 기본데이타를사용해서 총점,평균,평점 계산후 대입(2명)
		 */
		st1.tot = st1.kor + st1.eng + st1.math;
		st2.tot = st2.kor + st2.eng + st2.math;
		st1.avg = (st2.kor + st2.eng + st2.math)/3;
		st2.avg = (st2.kor + st2.eng + st2.math)/3;
		st1.hj = 'A';
		st2.hj = 'A';
		
		st1.rank =3;
		st2.rank =2;
		
		
		
		
		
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
			System.out.printf("%3d %4s %4d %4d %4d %4d %4.1f %3c %4d%n",st1.num,st1.name, st1.kor,st1.eng,st1.math,st1.tot,st1.avg,st1.hj,st1.rank );
			System.out.printf("%3d %4s %4d %4d %4d %4d %4.1f %3c %4d%n",st2.num,st2.name, st2.kor,st2.eng,st2.math,st2.tot,st2.avg,st2.hj,st2.rank );
	}

}