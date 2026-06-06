package service.transaction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import model.account.Account;
import model.category.Category;
import model.transaction.Transaction;
import pattern.IBudgetObserver;
import pattern.TransactionFactory;
import service.account.IAccountService;
public class TransactionService implements ITransactionService {
	private Map<String, Transaction> transactionStore = new HashMap<>();
	private Map<String, List<Transaction>> accountTransactions = new HashMap<>();
	private IAccountService accountService;
	public TransactionService(IAccountService accountService) {
		this.accountService = accountService;
	}
	@Override
	public boolean createTransaction(String type, double amount, Category category, String note, Account account1,
			Account account2, double fee, IBudgetObserver observer) {
		String id = UUID.randomUUID().toString();
		Transaction tx = TransactionFactory.createTransaction(type, id, amount, category, note, account1, account2, fee,
				observer);
		boolean result = tx.execute();
		if (result) {
			transactionStore.put(id, tx);
			String accId = account1.getId();
			accountTransactions.computeIfAbsent(accId, k -> new ArrayList<>()).add(tx);
			if (accountService != null) {
				accountService.saveAccount(account1);
				if (account2 != null) accountService.saveAccount(account2);
			}
		}
		return result;
	}
	@Override
	public List<Transaction> getTransactionHistory(String accountId) {
		return accountTransactions.getOrDefault(accountId, Collections.emptyList());
	}
	@Override
	public boolean deleteTransaction(String transactionId) {
		return transactionStore.remove(transactionId) != null;
	}
}
