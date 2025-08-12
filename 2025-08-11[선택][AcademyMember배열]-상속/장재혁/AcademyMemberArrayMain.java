package com.itwill04.array.academy;

public class AcademyMemberArrayMain {

	public static void main(String[] args) {
		AcademyMember[] members={
				new AcademyStudent(1, "KIM", "자바"),
				new AcademyStudent(2, "LEE", "리눅스"),
				new AcademyStudent(3, "KIM", "자바"),
				new AcademyStudent(4, "LEE", "IOT"),
				new AcademyGangsa(5, "CHOI", "파이썬"),
				new AcademyGangsa(6, "KIM", "자바"),
				new AcademyGangsa(7, "DIM", "자바"),
				new AcademyStaff(8, "AIM", "영업"),
				new AcademyStaff(9, "QIM", "생산")
		};
		
		System.out.println("1.AcademyMember 전체출력");
		for (AcademyMember member : members) {
			System.out.println(member);
			
		}
		
		
		
		
		System.out.println("2.번호 1   번 AcademyMember 한명 출력");
		for (AcademyMember member : members) {
            if (member.getNo() == 1) {
                System.out.println(member);
                break; // 번호는 유일하니까 찾으면 끝
            }
        }

		
		
		
		System.out.println("2.번호 2   번 AcademyMember 한명 출력");
		 for (AcademyMember member : members) {
	            if (member.getName().equals("KIM")) {
	                System.out.println(member);
	            }
	        }
		
		
		
		System.out.println("2.이름 KIM 인 AcademyMember 들   출력");
		  for (AcademyMember member : members) {
	            if (member.getName().equals("KIM")) {
	                System.out.println(member);
	            }
	        }
		
		
		
		/*******************************************************************************/
		System.out.println("3.AcademyMember 중에서 AcademyStudent들 출력");
		 for (AcademyMember member : members) {
	            if (member instanceof AcademyStudent) {
	                System.out.println(member);
	            }
	        }
		System.out.println("3.AcademyMember 중에서 AcademyGangsa들 출력");
		   for (AcademyMember member : members) {
	            if (member instanceof AcademyGangsa) {
	                System.out.println(member);
	            }
	        }
		System.out.println("3.AcademyMember 중에서 AcademyStaff들 출력");
		  for (AcademyMember member : members) {
	            if (member instanceof AcademyStaff) {
	                System.out.println(member);
	            }
	        }

		System.out.println("4.AcademyMember 중에서 자바 반  인 AcademyStudent 들 출력");
		for (AcademyMember member : members) {
            if (member instanceof AcademyStudent) {
                AcademyStudent stu = (AcademyStudent) member;
                if (stu.getBan().equals("자바")) {
                    System.out.println(stu);
                }
            }
        }
		System.out.println("4.AcademyMember 중에서 자바 과목인 AcademyGangsa  들 출력");
		for (AcademyMember member : members) {
            if (member instanceof AcademyGangsa) {
                AcademyGangsa gangsa = (AcademyGangsa) member;
                if (gangsa.getSubject().equals("자바")) {
                    System.out.println(gangsa);
                }
            }
        }
		System.out.println("4.AcademyMember 중에서 영업 부서인 AcademyStaff   들 출력");
		 for (AcademyMember member : members) {
	            if (member instanceof AcademyStaff) {
	                AcademyStaff staff = (AcademyStaff) member;
	                if (staff.getDepart().equals("영업")) {
	                    System.out.println(staff);
	                }
	            }
	        }
		/******************************************************************************/
		
	}

}