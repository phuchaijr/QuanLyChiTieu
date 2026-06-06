package model.transaction;

import model.account.Account;
import model.category.Category;

public class TransferTransaction extends Transaction {
	private Account fromAccount;
	private Account toAccount;
	private double fee;

	public TransferTransaction(String id, double amount, Category category, String note, Account fromAccount,
			Account toAccount, double fee) {
		super(id, amount, category, note);
		this.fromAccount = fromAccount;
		this.toAccount = toAccount;
		this.fee = fee;
	}

	@Override
	public boolean execute() {
		double totalDeduct = amount + fee;
		if (fromAccount.withdraw(totalDeduct)) {
			toAccount.deposit(amount);
			return true;
		}
		return false;
	}

	public Account getFromAccount() {
		return fromAccount;
	}

	public Account getToAccount() {
		return toAccount;
	}

	public double getFee() {
		return fee;
	}
}
