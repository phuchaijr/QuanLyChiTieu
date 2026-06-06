package pattern;

import model.account.Account;
import model.category.Category;
import model.transaction.ExpenseTransaction;
import model.transaction.IncomeTransaction;
import model.transaction.Transaction;
import model.transaction.TransferTransaction;

public class TransactionFactory {
	public static Transaction createTransaction(String type, String id, double amount, Category category, String note,
			Account account1, Account account2, double fee, IBudgetObserver observer) {

		switch (type.toUpperCase()) {
		case "INCOME":
			return new IncomeTransaction(id, amount, category, note, account1);

		case "EXPENSE":
			return new ExpenseTransaction(id, amount, category, note, account1, observer);

		case "TRANSFER":
			return new TransferTransaction(id, amount, category, note, account1, account2, fee);

		default:
			throw new IllegalArgumentException("Loại giao dịch không hợp lệ: " + type);
		}
	}
}
