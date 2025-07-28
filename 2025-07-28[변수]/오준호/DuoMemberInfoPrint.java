public class DuoMemberInfoPrint {

	public static void main(String[] args) {
		
		/*
		 * 1.변수선언
		 */
		int memberNo;
		String name;
		int residentNoFront;
		int residentNoBack;
		String gender;
		int marriageCount;
		boolean smoking;
		double height;
		char grade;
		String hairStyle;
		
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		memberNo = 250320;
		name = "오준호";
		residentNoFront = 0x1e5e5;
		residentNoBack = 0x3553f7;
		gender = "남";
		marriageCount = 0;
		smoking = false;
		height = 177.5;
		grade = 'A';
		hairStyle = "중";
		
		/*
		 * 3.변수 데이타 출력
		 */
		System.out.println("*************************");
		System.out.println("회원번호 : " + memberNo);
		System.out.println("이    름 : " + name);
		System.out.println("주민번호 : " + residentNoFront + "-" + residentNoBack);
		System.out.println("성    별 : " + gender);
		System.out.println("결혼횟수 : " + marriageCount);
		System.out.println("흡연여부 : " + smoking);
		System.out.println("키       : " + height);
		System.out.println("학    점 : " + grade);
		System.out.println("용    모 : " + hairStyle);
		System.out.println("**************************");
		
	}

}