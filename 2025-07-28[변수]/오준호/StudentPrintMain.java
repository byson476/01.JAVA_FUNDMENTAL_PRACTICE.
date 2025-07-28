public class StudentPrintMain{
	public static void main(String[] args) {
		/*
		 * 1.변수선언
		 */
		int student1Id;
		String student1Name;
		int student1Korean;
		int student1English;
		int student1Math;
		int student1Total;
		double student1Average;
		char student1Grade;
		int student1Rank;
		
		int student2Id;
		String student2Name;
		int student2Korean;
		int student2English;
		int student2Math;
		int student2Total;
		double student2Average;
		char student2Grade;
		int student2Rank;
		
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		student1Id = 1;
		student1Name = "오준호";
		student1Korean = 42;
		student1English = 56;
		student1Math = 78;
		student1Total = 334;
		student1Average = 34.8;
		student1Grade = 'A';
		student1Rank = 3;
		
		student2Id = 2;
		student2Name = "홍길동";
		student2Korean = 45;
		student2English = 53;
		student2Math = 76;
		student2Total = 334;
		student2Average = 34.8;
		student2Grade = 'A';
		student2Rank = 2;
		
		/*
		 * 3.변수 데이타 출력
		 */
		System.out.println("--------------학생 성적출력-------------------");
		System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
		System.out.println("-----------------------------------------------");
		System.out.println(" " + student1Id + "   " + student1Name + "   " + student1Korean + "   " + student1English + "   " + student1Math + "   " + student1Total + "  " + student1Average + "  " + student1Grade + "   " + student1Rank + "  ");
		System.out.println(" " + student2Id + "   " + student2Name + "   " + student2Korean + "   " + student2English + "   " + student2Math + "   " + student2Total + "  " + student2Average + "  " + student2Grade + "   " + student2Rank + "  ");
		System.out.println("-----------------------------------------------");
		
		
	}
}
