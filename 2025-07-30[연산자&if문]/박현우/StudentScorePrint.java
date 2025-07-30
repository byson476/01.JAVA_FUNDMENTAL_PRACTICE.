import java.util.Scanner;

public class StudentScorePrint {
	public static void main(String[] args) {
		/*
		 * 성적관리에서 학생2명 데이타를 담을 변수선언
		 * 	- 번호, 이름, 국어, 영어, 수학, 총점, 평균, 평점(A(90~100),B(80~89),C(70~79),D(60~69),F(0~59)), 석차
		 */
		int num1, num2;
		String name1, name2;
		int kor1, kor2, eng1, eng2, math1, math2;
		int total1, total2;
		double avg1, avg2;
		char rating1, rating2;
		int rank1,rank2;
		/*
		 * 학생 2명의 기본데이터(번호, 이름, 국어, 영어, 수학) 입력 
		 */
		num1 = 1;
		num2 = 2;
		name1 = "김경호";
		name2 = "김경수";
		kor1 = 42;
		kor2 = 45;
		eng1 = 56;
		eng2 = 53;
		math1 = 78;
		math2 = 76;
		total1 =0;
		total2 =0;
		avg1 =0.0;
		avg2 =0.0;
		rating1 = 'A';
		rating2 = 'A';
		rank1 = 3;
		rank2 = 2;
		/*
		 * 학생2명의 국어, 영어, 수학점수의 유효성체크
		 *   - 100점이 넘는 수나 음수가 입력되면 메세지를 출력하고 return(프로그램종료)한다.
		 */
		if (kor1 < 0 || kor1 > 100) {
			System.out.println("떙 ~ 입력범위 아님"+ kor1);
			return;
		}
		if (kor2 < 0 || kor2 > 100) {
			System.out.println("떙 ~ 입력범위 아님"+ kor2);
			return;
		}
		if (eng1 < 0 || eng1 > 100) {
			System.out.println("떙 ~ 입력범위 아님"+ eng1);
			return;
		}
		if (eng2 < 0 || eng2 > 100) {
			System.out.println("떙 ~ 입력범위 아님"+ eng2);
			return;
		}
		if (math1 < 0 || math1 > 100) {
			System.out.println("떙 ~ 입력범위 아님"+ math1);
			return;
		}
		if (math2 < 0 || math2 > 100) {
			System.out.println("떙 ~ 입력범위 아님"+ math2);
			return;
		}

		/*
		 * 학생 2명의 기본데이터(번호, 이름, 국어, 영어, 수학)를 이용해서
		 * 총점, 평균, 평점, 계산 후 대입 (석차는 0을 대입)
		 */
		total1 = kor1+eng1+math1;
		total2 = kor2+eng2+math2;
		avg1 =  total1/3.0;
		avg2 =  total2/3.0;
		if(avg1>=90) {
			rating1 = 'A';
		}else if(avg1>= 80) {
			rating1 = 'B';
		}else if(avg1>=70) {
			rating1 = 'C';
		}else if(avg1>=60) {
			rating1 = 'D';
		}else if(avg1>=50) {
			rating1 = 'E';
		}else {
			rating1 = 'F';
		}
		if(avg2>=90) {
			rating2 = 'A';
		}else if(avg2>= 80) {
			rating2 = 'B';
		}else if(avg2>=70) {
			rating2 = 'C';
		}else if(avg2>=60) {
			rating2 = 'D';
		}else if(avg2>=50) {
			rating2 = 'E';
		}else {
			rating2 = 'F';
		}
		rank1 = 0;
		rank2 = 0;		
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
		System.out.println("--------------학생 성적출력-------------------");
		System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
		System.out.println("-----------------------------------------------");
		System.out.printf("%3d %5s %4d %4d %4d %3d %5.1f %3c %4d \n",num1,name1,kor1,eng1,math1,total1,avg1,rating1,rank1 );
		System.out.printf("%3d %5s %4d %4d %4d %3d %5.1f %3c %4d \n",num2,name2,kor2,eng2,math2,total2,avg2,rating2,rank2 );		
		System.out.println("-----------------------------------------------");

	}
}
