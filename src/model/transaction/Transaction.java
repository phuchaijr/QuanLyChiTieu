package model.transaction;

import java.time.LocalDateTime;

import model.category.Category;

public abstract class Transaction {
	private final String id;
	protected final double amount;
	private final LocalDateTime timestamp;
	private final Category category;
	private final String note;

	public Transaction(String id, double amount, Category category, String note) {

		if (id == null || id.isBlank()) {
			throw new IllegalArgumentException("ID không được để trống");
		}

		if (amount <= 0) {
			throw new IllegalArgumentException("Số tiền phải lớn hơn 0");
		}

		if (category == null) {
			throw new IllegalArgumentException("Category không được null");
		}

		this.id = id;
		this.amount = amount;
		this.category = category;
		this.note = note;
		this.timestamp = LocalDateTime.now();
	}

	public abstract boolean execute();

	public String getId() {
		return id;
	}

	public double getAmount() {
		return amount;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public Category getCategory() {
		return category;
	}

	public String getNote() {
		return note;
	}

}
