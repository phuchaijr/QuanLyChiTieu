package pattern;

import java.util.List;

import model.budget.Budget;
import model.category.Category;

public class BudgetAlertSystem implements IBudgetObserver {
	private List<Budget> budgets;

	public BudgetAlertSystem(List<Budget> budgets) {
		this.budgets = budgets;
	}

	@Override
	public void onExpenseCreated(Category category, double amount) {
		for (Budget budget : budgets) {
			if (budget.getCategory().getId().equals(category.getId())) {
				budget.updateSpent(amount);
				if (budget.isExceeded()) {
					update(budget);
				}
			}
		}
	}

	public void update(Budget budget) {
		System.out.println("[CẢNH BÁO] Bạn đã tiêu quá hạn mức của mục [" + budget.getCategory().getName() + "]! "
				+ "Đã tiêu: " + budget.getCurrentSpent() + " / Hạn mức: " + budget.getLimitAmount());
	}
}
