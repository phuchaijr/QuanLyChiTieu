package model.account;

import model.user.User;

public class BankAccount extends Account {
	private String bankName;
	private String accountNumber;

	public BankAccount(String id, String accountName, double initialBalance, User owner, String bankName,
			String accountNumber) {
		super(id, accountName, initialBalance, owner);
		this.bankName = bankName;
		this.accountNumber = accountNumber;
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

	public String getBankName() {
		return bankName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}
}
