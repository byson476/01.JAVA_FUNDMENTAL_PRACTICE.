public class DuoMemberInfoPrint{
	public static void main(String[] args) {
		/*
		 * 1.변수선언
		 */
		int num2; //회원번호
		
		
		String name="김경호";
		
		int birthnum1, birthnum2;
		
		
		char sx1,sx2;
		
		
		int married0, married1,married2;
	
		
		boolean smk1,smk2;
		
		
		double hei;
		
		
		char grdA;
		char grdB;
		char grdC;
		char grdD;
		char grdE;
		char grdF;
		
		char look_A;
		char look_B;
		char look_C;
		
		
		
		
		/*
		 * 2.변수에 데이타(리터럴)대입
		 */
		num2=12345;
		
		name="김경호";
		
		birthnum1=235584;
		birthnum2=2631542;
		
		sx1='남';
		sx2='여';
		
		married0 = 0;
		married1 = 1;
		married2 = 2;
		
		smk1=true;
		smk2=false;
		
		hei=187.3;
		
		 grdA='A';
		 grdB='B';
		 grdC='C';
		 grdD='D';
		 grdE='E';
		 grdF='F';
		 
		 look_A='상';
		 look_B='중';
		 look_C='하';	
		/*
		 * 3.변수 데이타 출력
		 */
	System.out.println("************************************************************************************************");
	System.out.println("회원번호  	이름 	   주민번호		  성별	   결혼횟수	     흡연여부	   키	  학점	   용모 ");
	System.out.println(num2+" "+name+" "+birthnum1+"-"+birthnum2+" "+sx1+" "+married1+" "+smk1+" "+hei+" "+grdA+" "+look_C);
	System.out.println("************************************************************************************************");
	}
}
