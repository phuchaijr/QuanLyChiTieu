package model.transaction;

import model.account.Account;
import model.category.Category;
import pattern.IBudgetObserver;

public class ExpenseTransaction extends Transaction {

	private Account payAccount; // Tài khoản dùng để thanh toán
	private IBudgetObserver budgetObserver; // Thông báo xem vượt ngân sách không

	public ExpenseTransaction(String id, double amount, Category category, String note, Account payAccount,
			IBudgetObserver budgetObserver) {
		super(id, amount, category, note);
		this.payAccount = payAccount;
		this.budgetObserver = budgetObserver;
	}

	@Override
	public boolean execute() {
		boolean suscess = payAccount.withdraw(amount);
		if (suscess && budgetObserver != null) {
			budgetObserver.onExpenseCreated(getCategory(), amount);
		}
		return suscess;
	}

}
