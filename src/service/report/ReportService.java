package service.report;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.account.Account;
import model.category.Category;
import model.transaction.ExpenseTransaction;
import model.transaction.IncomeTransaction;
import model.transaction.Transaction;
import service.account.IAccountService;
import service.transaction.ITransactionService;

public class ReportService {
	private ITransactionService transactionService;
	private IAccountService accountService;

	public ReportService(ITransactionService transactionService, IAccountService accountService) {
		this.transactionService = transactionService;
		this.accountService = accountService;
	}

	public Map<Category, Double> generateMonthlyReport(String userId, int month, int year) {
		Map<Category, Double> report = new HashMap<>();
		List<Account> accounts = accountService.getAccountsByUser(userId);

		for (Account acc : accounts) {
			List<Transaction> txs = transactionService.getTransactionHistory(acc.getId());
			for (Transaction tx : txs) {
				if (tx.getTimestamp().getMonthValue() == month && tx.getTimestamp().getYear() == year
						&& tx instanceof ExpenseTransaction) {
					report.merge(tx.getCategory(), tx.getAmount(), Double::sum);
				}
			}
		}
		return report;
	}

	public double getTotalIncome(String userId, LocalDate startDate, LocalDate endDate) {
		return getTotalByType(userId, startDate, endDate, IncomeTransaction.class);
	}

	public double getTotalExpense(String userId, LocalDate startDate, LocalDate endDate) {
		return getTotalByType(userId, startDate, endDate, ExpenseTransaction.class);
	}

	private double getTotalByType(String userId, LocalDate start, LocalDate end, Class<? extends Transaction> type) {
		return accountService.getAccountsByUser(userId).stream()
				.flatMap(acc -> transactionService.getTransactionHistory(acc.getId()).stream())
				.filter(tx -> type.isInstance(tx)).filter(tx -> {
					LocalDate d = tx.getTimestamp().toLocalDate();
					return !d.isBefore(start) && !d.isAfter(end);
				}).mapToDouble(Transaction::getAmount).sum();
	}
}