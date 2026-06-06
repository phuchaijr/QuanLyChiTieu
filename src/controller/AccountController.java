package controller;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.account.Account;
import model.user.User;
import service.account.IAccountService;
import view.AccountPanel;

public class AccountController {
	private AccountPanel view;
	private IAccountService accountService;
	private User currentUser;

	public AccountController(AccountPanel view, IAccountService accountService, User currentUser) {
		this.view = view;
		this.accountService = accountService;
		this.currentUser = currentUser;
		initEvents();
		loadAccounts();
	}

	private void initEvents() {
		view.getBtnThemTaiKhoan().addActionListener(e -> openAddAccountDialog());
		view.getBtnSuaTaiKhoan().addActionListener(e -> openEditAccountDialog());
		view.getBtnXoaTaiKhoan().addActionListener(e -> deleteAccount());
		view.getBtnXemChiTiet().addActionListener(e -> viewAccountDetail());
	}

	private void loadAccounts() {
		view.clearTable();
		List<Account> accounts = accountService.getAccountsByUser(currentUser.getId());

		System.out.println("Số tài khoản: " + accounts.size());
		for (Account acc : accounts) {
			String type = acc.getClass().getSimpleName().replace("Account", "");
			String bank = "";
			String phone = "";
			if (acc instanceof model.account.BankAccount) {
				model.account.BankAccount b = (model.account.BankAccount) acc;
				bank = b.getBankName();
				phone = b.getAccountNumber();
			} else if (acc instanceof model.account.EWalletAccount) {
				model.account.EWalletAccount e = (model.account.EWalletAccount) acc;
				bank = e.getWalletProvider();
				phone = e.getPhoneNumber();
			}
			view.addAccountRow(acc.getId(), acc.getAccountName(), type, String.format("%.2f", acc.getBalance()), bank,
					phone);
		}
		view.getTable().revalidate();
		view.getTable().repaint();
	}

	private void openAddAccountDialog() {
		JDialog dialog = new JDialog();
		dialog.setTitle("Thêm Tài Khoản Mới");
		dialog.setSize(400, 300);
		dialog.setLocationRelativeTo(view);
		dialog.setModal(true);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Tên Tài Khoản:"), gbc);
		JTextField txtName = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtName, gbc);
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Loại:"), gbc);
		String[] types = { "CASH", "BANK", "EWALLET" };
		JComboBox<String> cmbType = new JComboBox<>(types);
		gbc.gridx = 1;
		panel.add(cmbType, gbc);
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(new JLabel("Số Dư:"), gbc);
		JTextField txtBalance = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtBalance, gbc);
		gbc.gridx = 0;
		gbc.gridy = 3;
		panel.add(new JLabel("Ngân Hàng:"), gbc);
		JTextField txtBank = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtBank, gbc);
		gbc.gridx = 0;
		gbc.gridy = 4;
		panel.add(new JLabel("Số Điện Thoại:"), gbc);
		JTextField txtPhone = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtPhone, gbc);
		JButton btnOk = new JButton("Lưu");
		JButton btnCancel = new JButton("Hủy");
		btnOk.addActionListener(e -> {
			try {
				String name = txtName.getText().trim();
				String type = (String) cmbType.getSelectedItem();
				double balance = Double.parseDouble(txtBalance.getText());
				String bank = txtBank.getText().trim();
				String phone = txtPhone.getText().trim();
				if (name.isEmpty() || balance <= 0) {
					JOptionPane.showMessageDialog(dialog, "Vui lòng nhập đầy đủ thông tin hợp lệ");
					return;
				}
				accountService.createAccount(currentUser.getId(), type, balance, name, bank, phone);
				JOptionPane.showMessageDialog(dialog, "Thêm tài khoản thành công!");
				loadAccounts();
				dialog.dispose();
				view.getTable().requestFocusInWindow();
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(dialog, "Số dư không hợp lệ");
			}
		});
		dialog.getRootPane().setDefaultButton(btnOk);
		btnOk.setFocusable(true);
		btnOk.requestFocusInWindow();
		btnCancel.addActionListener(e -> dialog.dispose());
		gbc.gridx = 0;
		gbc.gridy = 5;
		gbc.gridwidth = 2;
		JPanel btnPanel = new JPanel();
		btnPanel.add(btnOk);
		btnPanel.add(btnCancel);
		panel.add(btnPanel, gbc);
		dialog.add(panel, BorderLayout.CENTER);
		dialog.setVisible(true);
	}

	private void openEditAccountDialog() {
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
		dialog.setTitle("Sửa Tài Khoản");
		dialog.setSize(400, 250);
		dialog.setLocationRelativeTo(view);
		dialog.setModal(true);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Tên Tài Khoản:"), gbc);
		JTextField txtName = new JTextField(account.getAccountName(), 20);
		gbc.gridx = 1;
		panel.add(txtName, gbc);
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Số Dư Hiện Tại:"), gbc);
		JLabel lblBalance = new JLabel(String.format("%.2f", account.getBalance()));
		lblBalance.setFont(new Font("Arial", Font.BOLD, 14));
		gbc.gridx = 1;
		panel.add(lblBalance, gbc);
		JButton btnOk = new JButton("Lưu");
		JButton btnCancel = new JButton("Hủy");
		btnOk.addActionListener(e -> {
			String newName = txtName.getText().trim();
			if (newName.isEmpty()) {
				JOptionPane.showMessageDialog(dialog, "Tên tài khoản không được trống");
				return;
			}
			JOptionPane.showMessageDialog(dialog, "Cập nhật tài khoản thành công!");
			loadAccounts();
			dialog.dispose();
		});
		btnCancel.addActionListener(e -> dialog.dispose());
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.gridwidth = 2;
		JPanel btnPanel = new JPanel();
		btnPanel.add(btnOk);
		btnPanel.add(btnCancel);
		panel.add(btnPanel, gbc);
		dialog.add(panel, BorderLayout.CENTER);
		dialog.setVisible(true);
	}

	private void deleteAccount() {
		String accountId = view.getSelectedAccountId();
		if (accountId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn tài khoản");
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(view, "Bạn có chắc muốn xóa tài khoản này?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			currentUser.removeAccount(accountId);
			JOptionPane.showMessageDialog(view, "Xóa tài khoản thành công!");
			loadAccounts();
		}
	}

	private void viewAccountDetail() {
		String accountId = view.getSelectedAccountId();
		if (accountId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn tài khoản");
			return;
		}
		Account account = accountService.getAccountDetail(accountId);
		if (account != null) {
			String message = String.format("ID: %s\nTên: %s\nSố Dư: %.2f\nChủ Sở Hữu: %s", account.getId(),
					account.getAccountName(), account.getBalance(), account.getOwner().getUserName());
			JOptionPane.showMessageDialog(view, message, "Chi Tiết Tài Khoản", JOptionPane.INFORMATION_MESSAGE);
		}
	}
}
