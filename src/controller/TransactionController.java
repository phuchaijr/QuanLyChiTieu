package controller;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.account.Account;
import model.category.Category;
import model.transaction.Transaction;
import model.user.User;
import service.account.IAccountService;
import service.budget.BudgetService;
import service.transaction.ITransactionService;
import view.TransactionPanel;
public class TransactionController {
	private TransactionPanel view;
	private ITransactionService transactionService;
	private IAccountService accountService;
	private User currentUser;
	private BudgetService budgetService;
	public TransactionController(TransactionPanel view, ITransactionService transactionService,
			IAccountService accountService, BudgetService budgetService, User currentUser) {
		this.view = view;
		this.transactionService = transactionService;
		this.accountService = accountService;
		this.budgetService = budgetService;
		this.currentUser = currentUser;
		initEvents();
		loadAccounts();
	}
	private void initEvents() {
		view.getCmbAccount().addActionListener(e -> loadTransactions());
		view.getBtnThemGiaoDich().addActionListener(e -> openAddTransactionDialog());
		view.getBtnXoaGiaoDich().addActionListener(e -> deleteTransaction());
	}
	private void loadAccounts() {
		view.clearAccountCombo();
		List<Account> accounts = accountService.getAccountsByUser(currentUser.getId());
		for (Account acc : accounts) {
			view.addAccountToCombo(acc.getId(), acc.getAccountName());
		}
		if (!accounts.isEmpty()) {
			loadTransactions();
		}
	}
	public void refreshAccounts() {
		loadAccounts();
	}
	private void loadTransactions() {
		view.clearTable();
		String accountId = view.getSelectedAccountId();
		if (accountId == null) {
			return;
		}
		List<Transaction> transactions = transactionService.getTransactionHistory(accountId);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		for (Transaction tx : transactions) {
			view.addTransactionRow(
				tx.getId(),
				tx.getClass().getSimpleName().replace("Transaction", ""),
				tx.getCategory().getName(),
				String.format("%.2f", tx.getAmount()),
				tx.getNote() != null ? tx.getNote() : "",
				tx.getTimestamp().format(formatter)
			);
		}
	}
	private void openAddTransactionDialog() {
		String accountId = view.getSelectedAccountId();
		if (accountId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn tài khoản");
			return;
		}
		Account account = accountService.getAccountDetail(accountId);
		if (account == null) {
			JOptionPane.showMessageDialog(view, "Tài khoản không tồn tại");
			return;
		}
		JDialog dialog = new JDialog();
		dialog.setTitle("Thêm Giao Dịch");
		dialog.setSize(450, 400);
		dialog.setLocationRelativeTo(view);
		dialog.setModal(true);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Loại Giao Dịch:"), gbc);
		String[] types = { "Chi Tiêu", "Thu Nhập", "Chuyển Khoản" };
		JComboBox<String> cmbType = new JComboBox<>(types);
		gbc.gridx = 1;
		panel.add(cmbType, gbc);
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Danh Mục:"), gbc);
		JComboBox<String> cmbCategory = new JComboBox<>(new String[] { "Ăn uống", "Giao thông", "Giải trí", "Khác" });
		gbc.gridx = 1;
		panel.add(cmbCategory, gbc);
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(new JLabel("Số Tiền:"), gbc);
		JTextField txtAmount = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtAmount, gbc);
		gbc.gridx = 0;
		gbc.gridy = 3;
		panel.add(new JLabel("Ghi Chú:"), gbc);
		JTextArea txtNote = new JTextArea(3, 20);
		gbc.gridx = 1;
		panel.add(txtNote, gbc);
		JButton btnOk = new JButton("Lưu");
		JButton btnCancel = new JButton("Hủy");
		btnOk.addActionListener(e -> {
			try {
				String type = (String) cmbType.getSelectedItem();
				String categoryName = (String) cmbCategory.getSelectedItem();
				double amount = Double.parseDouble(txtAmount.getText());
				String note = txtNote.getText().trim();
				if (amount <= 0) {
					JOptionPane.showMessageDialog(dialog, "Số tiền phải lớn hơn 0");
					return;
				}
				Category category = new Category("cat-" + System.currentTimeMillis(), categoryName,
						enums.CategoryType.EXPENSE);
				boolean result = false;
				if ("Chi Tiêu".equals(type)) {
					result = transactionService.createTransaction("EXPENSE", amount, category, note, account, null,
							0, null);
				} else if ("Thu Nhập".equals(type)) {
					result = transactionService.createTransaction("INCOME", amount, category, note, account, null, 0,
							null);
				} else if ("Chuyển Khoản".equals(type)) {
					JOptionPane.showMessageDialog(dialog, "Chức năng chuyển khoản sẽ được bổ sung sau");
					return;
				}
				if (result) {
					if (budgetService != null) {
						budgetService.checkBudgetStatus(currentUser.getId(), category, amount);
					}
					JOptionPane.showMessageDialog(dialog, "Thêm giao dịch thành công!");
					loadTransactions();
					dialog.dispose();
				} else {
					JOptionPane.showMessageDialog(dialog, "Thêm giao dịch thất bại. Kiểm tra số dư tài khoản");
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(dialog, "Số tiền không hợp lệ");
			}
		});
		btnCancel.addActionListener(e -> dialog.dispose());
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.gridwidth = 2;
		JPanel btnPanel = new JPanel();
		btnPanel.add(btnOk);
		btnPanel.add(btnCancel);
		panel.add(btnPanel, gbc);
		dialog.getRootPane().setDefaultButton(btnOk);
		btnOk.setFocusable(true);
		btnOk.requestFocusInWindow();
		dialog.add(panel, BorderLayout.CENTER);
		dialog.setVisible(true);
	}
	private void deleteTransaction() {
		String transactionId = view.getSelectedTransactionId();
		if (transactionId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn giao dịch");
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(view, "Bạn có chắc muốn xóa giao dịch này?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			boolean result = transactionService.deleteTransaction(transactionId);
			if (result) {
				JOptionPane.showMessageDialog(view, "Xóa giao dịch thành công!");
				loadTransactions();
			} else {
				JOptionPane.showMessageDialog(view, "Xóa giao dịch thất bại");
			}
		}
	}
}
