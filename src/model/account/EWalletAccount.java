package model.account;

import model.user.User;

public class EWalletAccount extends Account {
	private String walletProvider;
	private String phoneNumber;

	public EWalletAccount(String id, String accountName, double initialBalance, User owner, String walletProvider,
			String phoneNumber) {
		super(id, accountName, initialBalance, owner);
		this.walletProvider = walletProvider;
		this.phoneNumber = phoneNumber;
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

	public String getWalletProvider() {
		return walletProvider;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}
}
