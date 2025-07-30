
public class StudentScorePrint {
	
	public static void main(String[] args) {
		
		int studentNo1, studentNo2;
		String name1, name2;
		int kor1, kor2, eng1, eng2, math1, math2, sum1, sum2;
		double avg1, avg2;
		char grade1 = '\u0000';
		char grade2 = '\u0000';
		int rank1, rank2;
		
		studentNo1 = 1;
		name1 = "김경호";
		kor1 = 42;
		eng1 = 56;
		math1 = 78;
		
		
		studentNo2 = 2;
		name2 = "김경수";
		kor2 = 45;
		eng2 = 53;
		math2 = 76;
		
		if(kor1 > 100 || kor1 < 0) {
			return;
		}else if(eng1 > 100 || eng1 < 0) {
			return;
		}else if (math1 > 100 || math1 < 0) {
			return;
		}else {
			sum1 = kor1 + eng1 + math1 ;
			avg1 = sum1 / 3.0;
		}
		if(sum1 > 150 ) {
			grade1 = 'A';
		}else if (sum1 > 100) {
			grade1 = 'B';
		}else if (sum1 > 50) {
		grade1 = 'C';
	}else {
		grade1 = 'D';
	}
		
		if(kor2 > 100 || kor2 < 0) {
			return;
		}else if(eng2 > 100 || eng2 < 0) {
			return;
		}else if (math2 > 100 || math2 < 0) {
			return;
		}else {
			sum2 = kor2 + eng2 + math2 ;
			avg2 = sum2 / 3.0;
		}
		
		if(sum2 > 150 ) {
			grade2 = 'A';
		}else if (sum2 > 100) {
			grade2 = 'B';
		}else if (sum2 > 50) {
			grade2 = 'C';
		}else {
			grade2 = 'D';
		}
		
		
		System.out.println("--------------학생 성적출력-------------------------");
		System.out.println("학번  이름   국어 영어 수학 총점 평균 평점 석차");
		System.out.println("---------------------------------------------------------");
		System.out.printf("%d      %s     %d  %d  %d  %d %.1f   %c \n",studentNo1,name1,kor1,eng1,math1,sum1,avg1,grade1 );
		System.out.printf("%d      %s     %d  %d  %d  %d %.1f   %c \n",studentNo2,name2,kor2,eng2,math2,sum2,avg2,grade2 );
		System.out.println("---------------------------------------------------------");
	}
}
		
		
		
		
		
		
		

