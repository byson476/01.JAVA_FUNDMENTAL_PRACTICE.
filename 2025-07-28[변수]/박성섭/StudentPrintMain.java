public class StudentPrintMain {

	public static void main(String[] args) {
		
		/*
		 * 1.변수선언
		 */
		
		int num1,num2;
		
		String name1,name2;
		
		int kor1;
		int kor2;
		int eng1;
		int eng2;
		int math1;
		int math2;
		int all1;
		int all2;
		double avg1;
		double avg2;
		char grdA;
		char grdB;
		char grdC;
		char grdD;
		char grdE;
		char grdF;
		
		int rank1;
		int rank2;
		int rank3;
		
		
		
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		num1=1;
		num2=2;
		
		name1="김경호";
		name2="김경수";
		
		grdA='A';
		grdB='B';
		grdB='C';
		grdD='D';
		grdE='E';
		grdF='F';
		
		rank1=1;
		rank2=2;
		rank3=3;
		
		kor1=42; eng1=56; math1=78; all1=334; avg1=34.8;
		kor2=45; eng2=53; math2=76; all2=334; avg2=34.8;
		
		/*
		 * 3.변수 데이타 출력
		 */
		System.out.println("--------------학생 성적출력-------------------");
		System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
		System.out.println("----------------------------------------------");
		System.out.println(num1+" "+name1+" "+kor1+" "+eng1+" "+math1+" "+all1+" "+avg1+" "+grdA+" "+rank3);
		System.out.println(num2+" "+name2+" "+kor2+" "+eng2+" "+math2+" "+all2+" "+avg2+" "+grdA+" "+rank2);
		
		
		System.out.println("----------------------------------------------");
	}

}