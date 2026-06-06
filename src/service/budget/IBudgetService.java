package service.budget;

import java.time.LocalDate;

import model.budget.Budget;
import model.category.Category;

public interface IBudgetService {
	Budget setBudget(String userId, Category category, double limit, LocalDate start, LocalDate end);

	void checkBudgetStatus(String userId, Category category, double amountSpent);
}
