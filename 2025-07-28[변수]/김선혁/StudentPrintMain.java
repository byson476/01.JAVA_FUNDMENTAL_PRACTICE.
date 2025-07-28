public class StudentPrintMain {

	public static void main(String[] args) {
		
		int studentNumber1, studentNumber2;
		String name1, name2;
		int korScore1, korScore2;
		int engScore1, engScore2;
		int mathScore1, mathScore2;
		int sum1, sum2;
		int avg1, avg2;
		char finalScore1, finalScore2;
		int grade1, grade2;
		
				
	studentNumber1 = 1;
	studentNumber2 = 2;
	
	name1 = "김기덕";
	name2 = "김덕수";
	
	korScore1 = 67;
	korScore2 = 61;
	
	engScore1 = 54;
	engScore2 = 74;
	
	mathScore1 = 98;
	mathScore2 = 77;
	
	sum1 = korScore1+engScore1+mathScore1;
	sum2 = korScore2+engScore2+mathScore2;
	
	avg1 = sum1/3;
	avg2 = sum2/3;
	
	finalScore1 = 'B';
	finalScore2 = 'C';
	
	grade1 = 2;
	grade2 = 3;
	
	
	System.out.println("--------------학생 성적출력-------------------");
	System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
	System.out.println("----------------------------------------------");
	System.out.println(studentNumber1+"   "+name1+"    "+korScore1+"  "+
	"  "+engScore1+"  "+mathScore1+"  "+sum1+"   "+avg1+"    "+finalScore1+"    "+grade1);
	System.out.println(studentNumber2+"   "+name2+"    "+korScore2+"  "+
			"  "+engScore2+"  "+mathScore2+"  "+sum2+"   "+avg2+"    "+finalScore2+"    "+grade2);
			
		
	}

}