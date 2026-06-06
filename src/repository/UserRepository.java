package repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.user.User;

public class UserRepository {
	private static final String FILE_PATH = "data/users.txt";
	private final Gson gson;

	public UserRepository() {
		this.gson = new GsonBuilder().setPrettyPrinting().create();
		ensureDirectory();
	}

	private void ensureDirectory() {
		try {
			Files.createDirectories(Paths.get("data"));
		} catch (IOException e) {
			System.err.println("Không thể tạo thư mục data: " + e.getMessage());
		}
	}

	public void saveUser(User user) {
		try {
			Map<String, User> users = loadAllUsers();
			users.put(user.getId(), user);

			Files.write(Paths.get(FILE_PATH), gson.toJson(users).getBytes());
		} catch (IOException e) {
			throw new RuntimeException("Lỗi khi lưu user: " + e.getMessage(), e);
		}
	}

	public User findById(String userId) {
		try {
			Map<String, User> users = loadAllUsers();
			return users.get(userId);
		} catch (IOException e) {
			System.err.println("Lỗi khi tìm user: " + e.getMessage());
		}
		return null;
	}

	public User findByUsername(String username) {
		try {
			Map<String, User> users = loadAllUsers();
			return users.values().stream().filter(u -> u.getUserName().equals(username)).findFirst().orElse(null);
		} catch (IOException e) {
			System.err.println("Lỗi khi tìm user theo username: " + e.getMessage());
		}
		return null;
	}

	public List<User> findAll() {
		try {
			return new ArrayList<>(loadAllUsers().values());
		} catch (IOException e) {
			System.err.println("Lỗi khi tải tất cả users: " + e.getMessage());
		}
		return new ArrayList<>();
	}

	public void deleteUser(String userId) {
		try {
			Map<String, User> users = loadAllUsers();
			users.remove(userId);
			Files.write(Paths.get(FILE_PATH), gson.toJson(users).getBytes());
		} catch (IOException e) {
			throw new RuntimeException("Lỗi khi xóa user: " + e.getMessage(), e);
		}
	}

	@SuppressWarnings("unchecked")
	private Map<String, User> loadAllUsers() throws IOException {
		if (!Files.exists(Paths.get(FILE_PATH))) {
			return new HashMap<>();
		}

		String content = new String(Files.readAllBytes(Paths.get(FILE_PATH)));
		if (content.trim().isEmpty()) {
			return new HashMap<>();
		}

		Map<String, Object> data = gson.fromJson(content, Map.class);
		Map<String, User> result = new HashMap<>();

		if (data != null) {
			for (Map.Entry<String, Object> entry : data.entrySet()) {
				User user = gson.fromJson(gson.toJson(entry.getValue()), User.class);
				result.put(entry.getKey(), user);
			}
		}

		return result;
	}
}
