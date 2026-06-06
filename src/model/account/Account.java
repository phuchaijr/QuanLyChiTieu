package model.account;
import model.user.User;
public abstract class Account {
	private String id;
	private String accountName;
	protected double balance;
	private transient User owner;// Chủ sở hữu tài khoản
	private String ownerId;
	public Account(String id, String accountName, double balance, User owner) {
		this.id = id;
		this.accountName = accountName;
		this.balance = balance;
		this.owner = owner;
		this.ownerId = owner != null ? owner.getId() : null;
	}
	public String getId() {
		return id;
	}
	public String getAccountName() {
		return accountName;
	}
	public double getBalance() {
		return balance;
	}
	public User getOwner() {
		return owner;
	}
	public String getOwnerId() {
		return ownerId;
	}
	public void setOwner(User owner) {
		this.owner = owner;
		this.ownerId = owner != null ? owner.getId() : null;
	}
	public abstract void deposit(double amount);
	public abstract boolean withdraw(double amount);
}
