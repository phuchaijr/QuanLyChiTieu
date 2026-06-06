package service.budget;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import model.budget.Budget;
import model.category.Category;
import model.user.User;
import service.user.IUserService;

public class BudgetService implements IBudgetService {
	private Map<String, List<Budget>> userBudgets = new HashMap<>();
	private IUserService userService;

	public BudgetService(IUserService userService) {
		this.userService = userService;
	}

	@Override
	public Budget setBudget(String userId, Category category, double limit, LocalDate start, LocalDate end) {
		User user = userService.getUserProfile(userId);
		String id = UUID.randomUUID().toString();
		Budget budget = new Budget(id, limit, category, start, end, user);
		userBudgets.computeIfAbsent(userId, k -> new ArrayList<>()).add(budget);
		return budget;
	}

	@Override

	public void checkBudgetStatus(String userId, Category category, double amountSpent) {
		List<Budget> budgets = userBudgets.getOrDefault(userId, Collections.emptyList());
		budgets.stream().filter(b -> b.getCategory().getId().equals(category.getId())).forEach(b -> {
			b.updateSpent(amountSpent);
			if (b.isExceeded()) {
				System.out.println("[CẢNH BÁO] Đã vượt hạn mức ngân sách: " + category.getName());
			}
		});
	}

	public List<Budget> getBudgetsByUser(String userId) {
		return userBudgets.getOrDefault(userId, Collections.emptyList());
	}
}
