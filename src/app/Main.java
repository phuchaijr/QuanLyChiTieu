package app;

import javax.swing.SwingUtilities;

import controller.LoginController;
import service.user.IUserService;
import service.user.UserService;
import view.LoginFrame;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			IUserService userService = new UserService();
			LoginFrame loginFrame = new LoginFrame();
			new LoginController(userService, loginFrame);
			loginFrame.setVisible(true);
		});
	}

}