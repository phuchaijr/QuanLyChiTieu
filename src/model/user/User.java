package model.user;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import enums.Role;
import model.account.Account;
public class User {
	private String id;
	private String userName;
	private String passwordHash;
	private Role role;
	private List<Account> accounts;
	public User(String id, String userName, String passwordHash, Role role) {
		this.id = id;
		this.userName = userName;
		this.passwordHash = passwordHash;
		this.role = role;
		this.accounts = new ArrayList<>();
	}
	public String getId() {
		return id;
	}
	public String getUserName() {
		return userName;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public List<Account> getAccounts() {
		return Collections.unmodifiableList(accounts);
	}
	public void addAccount(Account account) {
		accounts.add(account);
	}
	public void removeAccount(String accountId) {
		accounts.removeIf(a -> a.getId().equals(accountId));
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", userName=" + userName + ", passwordHash=" + passwordHash + ", role=" + role + "]";
	}
}
