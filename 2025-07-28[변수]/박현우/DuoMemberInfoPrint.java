
public class DuoMemberInfoPrint {

	public static void main(String[] args) {
		/*
		 * 1.변수선언
		 */
		int number;//회원번호
		String name;//이름
		int residentregistration1;//주민 앞자리
		int residentregistration2;//주민 뒷자리
		char gender;//성별
		int marriages; //결혼여부
		boolean smoking;//흡연
		double height;//키
		char unit; //학점
		String face;//용모
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		number=12345; // 회원번호
		name="김경호"; // 이름
		residentregistration1=235584;//주민 앞자리
		residentregistration2=2631542;//주민 뒷자리
		gender='남';//성별
		marriages=1;//결혼여부
		smoking=true;//흡연
		height=187.3;//키
		unit=65;//학점
		face="하";//용모
		/*
		 * 3.변수 데이타 출력
		 */
		
		System.out.println("**************************");
		System.out.println("회원번호 : "+number);
		System.out.println("이    름 : "+name);
		System.out.println("주민번호 : "+residentregistration1+"-"+residentregistration2);
		System.out.println("성    별 : "+gender);
		System.out.println("결혼횟수 : "+marriages);
		System.out.println("흡연여부 : "+smoking);
		System.out.println("키       : "+height);
		System.out.println("학    점 : "+unit);
		System.out.println("용    모 : "+face);
		System.out.println("**************************");
		
		/*
		**************************
		회원번호 : 236514   
		이    름 : 홍길동   
		주민번호 : 201212-3495039   
		성    별 : 남   
		결혼횟수 : 0   
		흡연여부 : true   
		키       : 178.3   
		학    점 : A   
		용    모 : 상(중)   
		**************************
		
		*************************************************************************************************
		회원번호  	이름 	   주민번호		  성별	   결혼횟수	     흡연여부	   키	  학점	   용모 
		************************************************************************************************
		12345	   김경호     235584-2631542     남          1         true       187.3      A       하
		 */
		
		System.out.println("******************************************************************************************************");
		System.out.println("회원번호  	이름 	 주민번호     성별	   결혼횟수	   흡연여부	 키	학점	 용모 ");		
		System.out.println("******************************************************************************************************");
		System.out.println(number+"     "+name+"   "+residentregistration1+"-"+residentregistration2+"	"+gender+"	      "+marriages+"	           "+smoking+"	       "+height+"	  "+unit+"	   "+face);
		
	}

}
