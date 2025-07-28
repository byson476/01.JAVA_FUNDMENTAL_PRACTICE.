public class DuoMemberInfoPrint{
	public static void main(String[] args) {
		/*
		 * 1.변수선언
		 */
		int userNumber;
		String name;
		String personalNumber;
		char gender;
		int marriage;
		boolean cigar;
		double height;
		double weight;
		String bloodType;
		char visual;
				
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		userNumber=236514;
		name="홍길동";
		personalNumber="201212-3495039";
		gender='남';
		marriage=0;
		cigar=true;
		height=178.3;
		weight=77.2;
		bloodType="AB";
		visual='상';
		
		/*
		 * 3.변수 데이타 출력
		 */
		System.out.println("*************************");
		System.out.println("회원번호 : "+userNumber);
		System.out.println("이    름 : "+name);
		System.out.println("주민번호 : "+personalNumber);
		System.out.println("성    별 : "+gender);
		System.out.println("결혼횟수 : "+marriage);
		System.out.println("흡연여부 : "+cigar);
		System.out.println("신    장 : "+height);
		System.out.println("체    중 : "+weight);
		System.out.println("혈 액 형 : "+bloodType);
		System.out.println("용    모 : "+visual);
		System.out.println("*************************");
	
		
		
	}
}
