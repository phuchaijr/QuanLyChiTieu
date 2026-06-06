package service.user;

import model.user.User;

public interface IUserService {
	boolean register(String username, String password);

	User login(String username, String password);

	boolean existsByUsername(String username);

	User getUserProfile(String userId);
}
