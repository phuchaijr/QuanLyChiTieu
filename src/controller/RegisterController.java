package controller;

import service.user.IUserService;
import view.LoginFrame;
import view.RegisterFrame;

public class RegisterController {
	private RegisterFrame view;
	private IUserService userService;

	public RegisterController(RegisterFrame view, IUserService userService) {
		super();
		this.view = view;
		this.userService = userService;
		initEnvents();
	}

	private void initEnvents() {
		view.getBtnRegister().addActionListener(a -> register());
		view.getBtnLogin().addActionListener(a -> openLogin());
		view.getBtnExit().addActionListener(a -> System.exit(0));
	}

	private void register() {
		String username = view.getUserName();
		String password = view.getPassword();
		String confirmPassword = view.getConfirmPassword();

		if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
			view.showMessage("Vui lòng nhập đầy đủ thông tin");
			return;
		}

		if (!password.equals(confirmPassword)) {
			view.showMessage("Xác nhận lại mật khẩu không đúng");
			return;
		}

		if (password.length() < 6) {
			view.showMessage("Mật khẩu phải có ít nhất 6 ký tự");
			return;
		}

		boolean success = userService.register(username, password);

		if (success) {
			view.showMessage("Đăng ký thành công. Vui lòng đăng nhập");
			openLogin();
		} else {
			view.showMessage("Tên đăng nhập đã tồn tại");
		}
	}

	private void openLogin() {
		LoginFrame login = new LoginFrame();
		new LoginController(userService, login);
		login.setVisible(true);
		view.dispose();
	}
}
