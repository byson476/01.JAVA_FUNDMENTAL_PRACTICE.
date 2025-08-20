package com.itwill05.service;

import java.util.Collections;

public class AccountServiceMain {
	public static void main(String[] args) {
		AccountService accountService = new AccountService();

		

		Account member1 = new Account(2132, "PAR", 12315, 1.1);
		accountService.addAccount(member1);
		accountService.print();
		System.out.println("0.AccountService객체야 Account추가(배열사이즈증가)[OPTION]");
		accountService.print();
		accountService.addAccount(1234, "CIM", 900000, 3.2);
		accountService.print();
		System.out.println("1.AccountService객체야 은행계좌들 총계좌수출력해줘");
		accountService.totAccountNumberPrint();
		System.out.println("2.AccountService객체야 은행계좌들 전체출력해줘");
		accountService.print();
		System.out.println("3.AccountService객체야 은행계좌들 총잔고 출력해줘");
		accountService.totBalancePrint();
		System.out.println("4.AccountService객체야 계좌번호줄께 계좌한개출력해줘");
		accountService.findByNoPrint(3333);
		accountService.findByNoPrint(7777);
		System.out.println("5.AccountService객체야 계좌잔고줄께 잔고이상인 계좌들출력해줘");
		accountService.findByBalancePrint(80000);
		System.out.println("6.AccountService객체야 계좌이율 인자로줄께 이율이상인 계좌들출력해줘");
		accountService.findByIyulPrint(6.7);
		System.out.println("7.AccountService객체야 계좌주이름 인자로줄께 계좌주이름과일치하는 계좌들출력해줘");
		accountService.findByNamePrint("KIM");
		System.out.println("8.AccountService객체야 계좌번호,입금할돈 인자로줄께 입금해줘");
		accountService.findByNoPrint(3333);
		accountService.ipGum(3333, 500);
		accountService.findByNoPrint(3333);
		System.out.println("9.AccountService객체야 계좌번호,출금할돈 인자로줄께 출금해줘");
		accountService.findByNoPrint(3333);
		accountService.chulGum(3333, 500);
		accountService.findByNoPrint(3333);
		System.out.println("10.AccountService객체야 계좌를 잔고순으로 오름차순정렬해줘");
		accountService.sortByBalanceAscending();
		accountService.print();
		System.out.println("11.AccountService객체야 계좌를 잔고순으로 내림차순정렬해줘");
		accountService.sortByBalanceDescending();
		accountService.print();

		accountService.sort(4, 1);
		accountService.print();

		accountService.sort(AccountService.SORT_BY_NO, AccountService.SORT_ASC);
		System.out.println("12.AccountService객체야 계좌객체줄께 (이름,잔고,이율) 수정(update)해줘)[OPTION]");
		Account member2 = new Account(1111, "PAR", 122222, 2.1);
		accountService.updateAccount(member2);
		accountService.print();

		System.out.println("13.AccountService객체야 번호,이름,잔고,이율 계좌 데이타줄께 이름,잔고,이율 수정(update)해줘)[OPTION]");

		accountService.updateAccount(2222, "JKA", 25252525, 1.2);
		accountService.print();
	
	}
}