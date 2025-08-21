package com.itwill05.service.collection.account;

import java.util.Comparator;

public class AccountBalanceAscendingComparator implements Comparator<Account> {

	@Override
	public int compare(Account account1, Account account2) {
		// TODO Auto-generated method stub
		return account1.getBalance() - account2.getBalance();
	}
}
