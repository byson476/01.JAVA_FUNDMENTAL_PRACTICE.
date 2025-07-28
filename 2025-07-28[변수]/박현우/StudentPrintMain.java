
public class StudentPrintMain {

	public static void main(String[] args) {

		/*
		 * 변수선언
		 */
		int number1,number2;//학번
		String name1,name2;//이름
		int kor1,eng1,math1,kor2,eng2,math2;//국어,영어,수학
		int totalscore1,totalscore2;//총점
		double average1,average2;//평균
		char rating1,rating2;//평점
		int rank1,rank2;//석차
		/*
		 * 변수에데이타 대입
		 */
		number1 = 1;
		number2 = 2;
		name1="김경호";
		name2="김경수";
		kor1 = 42; 
		kor2 = 45;
		eng1 = 56;
		eng2 = 53;
		math1 = 78;
		math2 = 76;
		totalscore1 = 334;
		totalscore2 = 334;
		average1 = 34.8;
		average2 = 34.8;
		rating1 =65;
		rating2 = 65;
		rank1 = 3;
		rank2 = 2;
		/*
		 * 변수내용출력
		 --------------학생 성적출력-------------------
		 학번  이름   국어 영어 수학 총점 평균 평점 석차
	     -----------------------------------------------
 		 1   김경호   42   56   78   334  34.8  A   3  
 	  	 2   김경수   45   53   76   334  34.8  A   2  
		 -----------------------------------------------
		 */
		System.out.println("---------------학생 성적출력--------------------");
		System.out.println(" 학번  이름   국어 영어 수학 총점 평균 평점 석차");
		System.out.println("------------------------------------------------");
		System.out.println(number1+"     "+name1+"   "+kor1+"   "+eng1+"   "+math1+"   "+totalscore1+"  "+average1+"   "+rating1+"   "+rank1);
		System.out.println(number2+"     "+name2+"   "+kor2+"   "+eng2+"   "+math2+"   "+totalscore2+"  "+average2+"   "+rating2+"   "+rank2);
		System.out.println("------------------------------------------------");
	}
	

}
