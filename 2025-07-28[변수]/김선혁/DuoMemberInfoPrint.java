public class DuoMemberInfoPrint{
	public static void main(String[] args) {
		
		int memberNumber;
		String name;
		String residentNumber;
		char gender;
		int marriedNumber;
		boolean isSmoked;
		double height;
		char score;
		char bodyClean;
		
		
		
		
		memberNumber = 12365;
		name = "김기덕";
		residentNumber = "970205-1746352";
		gender = 'M';
		marriedNumber = 2;
		isSmoked = false;
		height = 178.4;
		score = 'B';
		bodyClean = '중';
		
		
		System.out.println("**************************************************************************************************************");
		System.out.println("회원번호  	이름 	   주민번호		  성별	   결혼횟수	     흡연여부	   키	  학점	   용모");
		System.out.println("**************************************************************************************************************");
		System.out.println(memberNumber+"          "+name+"   "+residentNumber+"              "+gender+"          "+marriedNumber+"              "
		+isSmoked+"       "+height+"     "+score+"       "+bodyClean);
		
	}
}
