package controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import model.account.Account;
import model.budget.Budget;
import model.category.Category;
import model.user.User;
import service.account.IAccountService;
import service.budget.BudgetService;
import service.report.ReportService;
import view.ReportPanel;

public class ReportController {
	private ReportPanel view;
	private ReportService reportService;
	private IAccountService accountService;
	private BudgetService budgetService;
	private User currentUser;

	public ReportController(ReportPanel view, ReportService reportService, IAccountService accountService,
			BudgetService budgetService, User currentUser) {
		this.view = view;
		this.reportService = reportService;
		this.accountService = accountService;
		this.budgetService = budgetService;
		this.currentUser = currentUser;
		initEvents();
		loadInitialReport();
	}

	private void initEvents() {
		view.getBtnLoc().addActionListener(e -> generateReport());
		view.getBtnXuatBaoCao().addActionListener(e -> exportReport());
		view.getBtnSwitchChart().addActionListener(e -> view.switchChartMode());
	}

	private void loadInitialReport() {
		LocalDate now = LocalDate.now();
		LocalDate start = LocalDate.of(now.getYear(), now.getMonthValue(), 1);
		LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
		generatePeriodReport(start, end);
	}

	private void generateReport() {
		try {
			String fromStr = view.getFromDate();
			String toStr = view.getToDate();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate fromDate = LocalDate.parse(fromStr, formatter);
			LocalDate toDate = LocalDate.parse(toStr, formatter);
			if (fromDate.isAfter(toDate)) {
				JOptionPane.showMessageDialog(view, "Từ ngày phải trước đến ngày");
				return;
			}
			generatePeriodReport(fromDate, toDate);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(view, "Định dạng ngày không hợp lệ (dd/MM/yyyy)");
		}
	}

	private void generateMonthlyReport(int month, int year) {
		view.clearTable();
		Map<Category, Double> report = reportService.generateMonthlyReport(currentUser.getId(), month, year);
		double totalExpense = report.values().stream().mapToDouble(Double::doubleValue).sum();
		for (Map.Entry<Category, Double> entry : report.entrySet()) {
			String category = entry.getKey().getName();
			double amount = entry.getValue();
			double percentage = totalExpense > 0 ? (amount / totalExpense) * 100 : 0;
			view.addReportRow(
				category,
				String.format("%.2f", amount),
				String.format("%.1f%%", percentage)
			);
		}
		updateStatisticsLabels(month, year);
	}

	private void generatePeriodReport(LocalDate fromDate, LocalDate toDate) {
		view.clearTable();
		view.clearMonthTable();
		view.clearBudgetTable();
		double totalIncome = reportService.getTotalIncome(currentUser.getId(), fromDate, toDate);
		double totalExpense = reportService.getTotalExpense(currentUser.getId(), fromDate, toDate);
		Map<String, Double> combinedCategoryData = new HashMap<>();
		LocalDate current = LocalDate.of(fromDate.getYear(), fromDate.getMonthValue(), 1);
		while (!current.isAfter(toDate)) {
			int month = current.getMonthValue();
			int year = current.getYear();
			Map<Category, Double> monthlyData = reportService.generateMonthlyReport(currentUser.getId(), month, year);
			double monthIncome = reportService.getTotalIncome(currentUser.getId(), current.withDayOfMonth(1),
				current.withDayOfMonth(current.lengthOfMonth()));
			double monthExpense = reportService.getTotalExpense(currentUser.getId(), current.withDayOfMonth(1),
				current.withDayOfMonth(current.lengthOfMonth()));
			view.addMonthRow(
				current.getMonth().name() + " " + year,
				String.format("%.2f", monthIncome),
				String.format("%.2f", monthExpense),
				String.format("%.2f", monthIncome - monthExpense)
			);
			for (Map.Entry<Category, Double> entry : monthlyData.entrySet()) {
				view.addReportRow(
					entry.getKey().getName(),
					String.format("%.2f", entry.getValue()),
					String.format("%.1f%%", totalExpense > 0 ? (entry.getValue() / totalExpense) * 100 : 0)
				);
				combinedCategoryData.merge(entry.getKey().getName(), entry.getValue(), Double::sum);
			}
			current = current.plusMonths(1);
		}
		view.setChartData(combinedCategoryData);
		populateBudgetSummary();
		view.setTotalIncomeLabel(String.format("%.2f VND", totalIncome));
		view.setTotalExpenseLabel(String.format("%.2f VND", totalExpense));
		view.setBalanceLabel(String.format("%.2f VND", totalIncome - totalExpense));
	}

	private void populateBudgetSummary() {
		if (budgetService == null) {
			return;
		}
		view.clearBudgetTable();
		for (Budget budget : budgetService.getBudgetsByUser(currentUser.getId())) {
			double remaining = budget.getLimitAmount() - budget.getCurrentSpent();
			String status = budget.isExceeded() ? "⚠️ Vượt hạn" : "✓ Bình thường";
			view.addBudgetRow(
				budget.getCategory().getName(),
				String.format("%.2f", budget.getLimitAmount()),
				String.format("%.2f", budget.getCurrentSpent()),
				String.format("%.2f", remaining),
				status
			);
		}
	}

	private void updateStatisticsLabels(int month, int year) {
		LocalDate startDate = LocalDate.of(year, month, 1);
		LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
		double totalIncome = reportService.getTotalIncome(currentUser.getId(), startDate, endDate);
		double totalExpense = reportService.getTotalExpense(currentUser.getId(), startDate, endDate);
		view.setTotalIncomeLabel(String.format("%.2f VND", totalIncome));
		view.setTotalExpenseLabel(String.format("%.2f VND", totalExpense));
		view.setBalanceLabel(String.format("%.2f VND", totalIncome - totalExpense));
	}

	private void exportReport() {
		try {
			String report = generateTextReport();
			JOptionPane.showMessageDialog(view, "Báo cáo:\n\n" + report, "Xuất Báo Cáo",
				JOptionPane.INFORMATION_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(view, "Không thể xuất báo cáo: " + ex.getMessage());
		}
	}

	private String generateTextReport() {
		StringBuilder sb = new StringBuilder();
		sb.append("BÁO CÁO TÀI CHÍNH\n");
		sb.append("================\n\n");
		List<Account> accounts = accountService.getAccountsByUser(currentUser.getId());
		double totalBalance = accounts.stream().mapToDouble(Account::getBalance).sum();
		sb.append("TỔNG SỐ DƯ: ").append(String.format("%.2f", totalBalance)).append(" VND\n\n");
		sb.append("DANH SÁCH TÀI KHOẢN:\n");
		for (Account acc : accounts) {
			sb.append("  - ").append(acc.getAccountName()).append(": ").append(String.format("%.2f", acc.getBalance()))
				.append(" VND\n");
		}
		return sb.toString();
	}
}
