package com.itwill05.service.collection.account;

import java.util.Comparator;

public class AccountBalanceDesceningingComparator implements Comparator<Account> {

	@Override
	public int compare(Account account1, Account account2) {
		// TODO Auto-generated method stub
		return account2.getBalance() - account1.getBalance();
	}


}
