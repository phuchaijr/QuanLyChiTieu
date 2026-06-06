package controller;
import model.user.User;
import service.account.AccountService;
import service.account.IAccountService;
import service.budget.BudgetService;
import service.report.ReportService;
import service.transaction.ITransactionService;
import service.transaction.TransactionService;
import service.user.IUserService;
import view.DashBoardFrame;
import view.LoginFrame;
import view.RegisterFrame;
public class LoginController {
	private IUserService userService;
	private LoginFrame view;
	public LoginController(IUserService userService, LoginFrame view) {
		super();
		this.userService = userService;
		this.view = view;
		initEvents();
	}
	private void initEvents() {
		view.getBtnLogin().addActionListener(e -> login());
		view.getBtnRegister().addActionListener(e -> openRegister());
		view.getBtnExit().addActionListener(e -> System.exit(0));
	}
	private void login() {
		String username = view.getUsername();
		String password = view.getPassword();
		if (username.isEmpty() || password.isEmpty()) {
			view.showMessage("Vui lòng nhập đầy đủ thông tin");
			return;
		}
		User user = userService.login(username, password);
		if (user != null) {
			view.showMessage("Đăng nhập thành công");
			IAccountService accountService = new AccountService(userService);
			ITransactionService transactionService = new TransactionService(accountService);
			BudgetService budgetService = new BudgetService(userService);
			ReportService reportService = new ReportService(transactionService, accountService);
			DashBoardFrame dashboard = new DashBoardFrame(user.getUserName());
			new DashBoardController(dashboard, user, userService, accountService, transactionService, budgetService, reportService);
			dashboard.setVisible(true);
			view.dispose();
		} else {
			view.showMessage("Tên đăng nhập hoặc mật khẩu không đúng");
		}
	}
	private void openRegister() {
		RegisterFrame register = new RegisterFrame();
		new RegisterController(register, userService);
		register.setVisible(true);
		view.dispose();
	}
}
