package service.user;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import enums.Role;
import model.user.User;
public class UserService implements IUserService {
	private Map<String, User> userStore = new HashMap<>();
	@Override
	public boolean register(String username, String password) {
		boolean exists = userStore.values().stream().anyMatch(u -> u.getUserName().equals(username));
		if (exists) {
			return false;
		}
		String hashedPw = hashPassword(password);
		String id = UUID.randomUUID().toString();
		User user = new User(id, username, hashedPw, Role.USER);
		userStore.put(id, user);
		return true;
	}
	@Override
	public User login(String username, String password) {
		String hashedPassword = hashPassword(password);
		return userStore.values().stream()
				.filter(u -> username.equals(u.getUserName()) && hashedPassword.equals(u.getPasswordHash())).findFirst()
				.orElse(null);
	}
	@Override
	public User getUserProfile(String userId) {
		return userStore.get(userId);
	}
	private String hashPassword(String password) {
		return Integer.toHexString(password.hashCode()); // Đơn giản hóa
	}
	@Override
	public boolean existsByUsername(String username) {
		return false;
	}
}
