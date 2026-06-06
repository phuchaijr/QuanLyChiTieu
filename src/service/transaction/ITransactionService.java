package service.transaction;

import java.util.List;

import model.account.Account;
import model.category.Category;
import model.transaction.Transaction;
import pattern.IBudgetObserver;

public interface ITransactionService {
	boolean createTransaction(String type, double amount, Category category, String note, Account account1,
			Account account2, double fee, IBudgetObserver observer);

	List<Transaction> getTransactionHistory(String accountId);

	boolean deleteTransaction(String transactionId);
}
