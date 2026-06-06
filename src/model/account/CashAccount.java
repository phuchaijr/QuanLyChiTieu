package model.account;

import model.user.User;

public class CashAccount extends Account {

	public CashAccount(String id, String accountName, double balance, User owner) {
		super(id, accountName, balance, owner);
	}

	@Override
	public void deposit(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException(" Số tiền không hợp lệ");
		}
		balance += amount;

	}

	@Override
	public boolean withdraw(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException(" Số tiền không hợp lệ");
		} else if (amount > balance) {
			return false;
		}
		balance -= amount;
		return true;
	}

}
