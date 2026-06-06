package model.transaction;

import model.account.Account;
import model.category.Category;

public class IncomeTransaction extends Transaction {

	private Account receiveAccount; // Tài khoản nhận tiền

	public IncomeTransaction(String id, double amount, Category category, String note, Account receiveAccount) {
		super(id, amount, category, note);
		this.receiveAccount = receiveAccount;
	}

	@Override
	public boolean execute() {
		receiveAccount.deposit(amount);
		return true;
	}

	public Account getReceiveAccount() {
		return receiveAccount;
	}

}
