package controller;

import model.user.User;
import service.account.IAccountService;
import service.budget.BudgetService;
import service.report.ReportService;
import service.transaction.ITransactionService;
import service.user.IUserService;
import view.AccountPanel;
import view.BudgetPanel;
import view.DashBoardFrame;
import view.LoginFrame;
import view.ReportPanel;
import view.TransactionPanel;

public class DashBoardController {
	private final DashBoardFrame view;
	private final User currentUser;
	private final IUserService userService;
	private final IAccountService accountService;
	private final ITransactionService transactionService;
	private final BudgetService budgetService;
	private final ReportService reportService;
	private TransactionController transactionController;

	public DashBoardController(DashBoardFrame view, User currentUser, IUserService userService,
			IAccountService accountService, ITransactionService transactionService, BudgetService budgetService,
			ReportService reportService) {
		this.view = view;
		this.currentUser = currentUser;
		this.userService = userService;
		this.accountService = accountService;
		this.transactionService = transactionService;
		this.budgetService = budgetService;
		this.reportService = reportService;
		initEvents();
		initSubPanels();
		view.setHeaderTitle("Tổng Quan");
		view.showCard("TRANG_CHU");
	}

	private void initSubPanels() {
		AccountPanel accountPanel = new AccountPanel();
		new AccountController(accountPanel, accountService, currentUser);
		view.registerPanel("TAI_KHOAN", accountPanel);
		TransactionPanel transactionPanel = new TransactionPanel();
		transactionController = new TransactionController(transactionPanel, transactionService, accountService,
				budgetService, currentUser);
		view.registerPanel("GIAO_DICH", transactionPanel);
		BudgetPanel budgetPanel = new BudgetPanel();
		new BudgetController(budgetPanel, budgetService, currentUser);
		view.registerPanel("NGAN_SACH", budgetPanel);
		ReportPanel reportPanel = new ReportPanel();
		new ReportController(reportPanel, reportService, accountService, budgetService, currentUser);
		view.registerPanel("BAO_CAO", reportPanel);
	}

	private void initEvents() {
		view.getBtnTaiKhoan().addActionListener(e -> {
			view.setHeaderTitle("Quản Lý Tài Khoản");
			view.showCard("TAI_KHOAN");
		});
		view.getBtnGiaoDich().addActionListener(e -> {
			view.setHeaderTitle("Lịch Sử Giao Dịch");
			if (transactionController != null) {
				transactionController.refreshAccounts();
			}
			view.showCard("GIAO_DICH");
		});
		view.getBtnNganSach().addActionListener(e -> {
			view.setHeaderTitle("Quản Lý Ngân Sách");
			view.showCard("NGAN_SACH");
		});
		view.getBtnBaoCao().addActionListener(e -> {
			view.setHeaderTitle("Báo Cáo & Thống Kê");
			view.showCard("BAO_CAO");
		});
		view.getBtnDangXuat().addActionListener(e -> handleLogout());
	}

	private void handleLogout() {
		view.dispose();
		LoginFrame loginFrame = new LoginFrame();
		new LoginController(userService, loginFrame);
		loginFrame.setVisible(true);
	}

	public User getCurrentUser() {
		return currentUser;
	}

	public IAccountService getAccountService() {
		return accountService;
	}

	public ITransactionService getTransactionService() {
		return transactionService;
	}

	public BudgetService getBudgetService() {
		return budgetService;
	}

	public ReportService getReportService() {
		return reportService;
	}

	public DashBoardFrame getView() {
		return view;
	}
}
