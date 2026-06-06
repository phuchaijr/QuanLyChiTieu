package repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

import model.account.Account;

public class AccountRepository {
	private static final String FILE_PATH = "data/accounts.json";
	private final Gson gson;

	public AccountRepository() {
		this.gson = GsonProvider.getGson();
		ensureDirectory();
	}

	private void ensureDirectory() {
		try {
			Files.createDirectories(Paths.get("data"));
		} catch (IOException e) {
			System.err.println("Không thể tạo thư mục data: " + e.getMessage());
		}
	}

	public void saveAccount(Account account) {
		try {
			Map<String, Account> accounts = loadAllAccounts();
			accounts.put(account.getId(), account);

			Files.write(Paths.get(FILE_PATH), gson.toJson(accounts).getBytes());
		} catch (IOException e) {
			throw new RuntimeException("Lỗi khi lưu account: " + e.getMessage(), e);
		}
	}

	public Account findById(String accountId) {
		try {
			Map<String, Account> accounts = loadAllAccounts();
			return accounts.get(accountId);
		} catch (IOException e) {
			System.err.println("Lỗi khi tìm account: " + e.getMessage());
		}
		return null;
	}

	public List<Account> findByUserId(String userId) {
		try {
			Map<String, Account> accounts = loadAllAccounts();
			List<Account> result = new ArrayList<>();
			for (Account account : accounts.values()) {
				if (account.getOwner().getId().equals(userId)) {
					result.add(account);
				}
			}
			return result;
		} catch (IOException e) {
			System.err.println("Lỗi khi tìm accounts của user: " + e.getMessage());
		}
		return new ArrayList<>();
	}

	public List<Account> findAll() {
		try {
			return new ArrayList<>(loadAllAccounts().values());
		} catch (IOException e) {
			System.err.println("Lỗi khi tải tất cả accounts: " + e.getMessage());
		}
		return new ArrayList<>();
	}

	public void deleteAccount(String accountId) {
		try {
			Map<String, Account> accounts = loadAllAccounts();
			accounts.remove(accountId);
			Files.write(Paths.get(FILE_PATH), gson.toJson(accounts).getBytes());
		} catch (IOException e) {
			throw new RuntimeException("Lỗi khi xóa account: " + e.getMessage(), e);
		}
	}

	@SuppressWarnings("unchecked")
	private Map<String, Account> loadAllAccounts() throws IOException {
		if (!Files.exists(Paths.get(FILE_PATH))) {
			return new HashMap<>();
		}

		String content = new String(Files.readAllBytes(Paths.get(FILE_PATH)));
		if (content.trim().isEmpty()) {
			return new HashMap<>();
		}

		Map<String, Object> data = gson.fromJson(content, Map.class);
		Map<String, Account> result = new HashMap<>();

		if (data != null) {
			for (Map.Entry<String, Object> entry : data.entrySet()) {
				Account account = gson.fromJson(gson.toJson(entry.getValue()), Account.class);
				result.put(entry.getKey(), account);
			}
		}

		return result;
	}
}
