package pattern;

import model.category.Category;

public interface IBudgetObserver {
	void onExpenseCreated(Category category, double amount);
}
