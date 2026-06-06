package model.budget;

import java.time.LocalDate;
import model.category.Category;
import model.user.User;

public class Budget {
	private String id;
	private double limitAmount;
	private double currentSpent;
	private Category category;
	private LocalDate startDate;
	private LocalDate endDate;
	private User user;

	public Budget(String id, double limitAmount, Category category, LocalDate startDate, LocalDate endDate, User user) {
		this.id = id;
		this.limitAmount = limitAmount;
		this.currentSpent = 0;
		this.category = category;
		this.startDate = startDate;
		this.endDate = endDate;
		this.user = user;
	}

	public void updateSpent(double amount) {
		this.currentSpent += amount;
	}

	public boolean isExceeded() {
		return currentSpent > limitAmount;
	}

	public String getId() {
		return id;
	}

	public double getLimitAmount() {
		return limitAmount;
	}

	public double getCurrentSpent() {
		return currentSpent;
	}

	public Category getCategory() {
		return category;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public User getUser() {
		return user;
	}

	public void setLimitAmount(double limitAmount) {
		this.limitAmount = limitAmount;
	}

	public void setCurrentSpent(double currentSpent) {
		this.currentSpent = currentSpent;
	}
}