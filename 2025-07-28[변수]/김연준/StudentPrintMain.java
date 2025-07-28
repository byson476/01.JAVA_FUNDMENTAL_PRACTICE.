public class StudentPrintMain {

	public static void main(String[] args) {
		
		/*
		 * 1.변수선언
		 */
		int number1,number2;
		String name1,name2;
		int kor1,kor2;
		int eng1,eng2;
		int math1,math2;
		int total1,total2;
		double avg1,avg2;
		char grade1,grade2;
		int rank1,rank2;
				
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		number1=1;number2=2;
		name1="김경호";name2="김경수";
		kor1=42;kor2=45;
		eng1=56;eng2=53;
		math1=78;math2=76;
		total1=kor1+eng1+math1;total2=kor2+eng2+math2;
		avg1=total1/3;avg2=total2/3;
		grade1='A';grade2='A';
		rank1=2;rank2=3;
		
		/*
		 * 3.변수 데이타 출력
		 */
		System.out.println("----------------학생 성적출력---------------------");
		System.out.println("학번  이름   국어 영어 수학 총점  평균 평점 석차");
		System.out.println("--------------------------------------------------");
		System.out.println(" "+number1+"   "+name1+"   "+kor1+"   "+eng1+"   "+math1+"   "+total1+"  "+avg1+"   "+grade1+"    "+rank1);
		System.out.println(" "+number2+"   "+name2+"   "+kor2+"   "+eng2+"   "+math2+"   "+total2+"  "+avg2+"   "+grade2+"    "+rank2);
		System.out.println("--------------------------------------------------");
		
	}

}