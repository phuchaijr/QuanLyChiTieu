package model.category;

import enums.CategoryType;

public class Category {
	private String id;
	private String name;
	private CategoryType type;

	public Category(String id, String name, CategoryType type) {
		this.id = id;
		this.name = name;
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public CategoryType getType() {
		return type;
	}

}
