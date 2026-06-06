package controller;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.budget.Budget;
import model.category.Category;
import model.user.User;
import service.budget.BudgetService;
import view.BudgetPanel;
public class BudgetController {
	private BudgetPanel view;
	private BudgetService budgetService;
	private User currentUser;
	public BudgetController(BudgetPanel view, BudgetService budgetService, User currentUser) {
		this.view = view;
		this.budgetService = budgetService;
		this.currentUser = currentUser;
		initEvents();
		loadBudgets();
	}
	private void initEvents() {
		view.getBtnThemNganSach().addActionListener(e -> openAddBudgetDialog());
		view.getBtnSuaNganSach().addActionListener(e -> openEditBudgetDialog());
		view.getBtnXoaNganSach().addActionListener(e -> deleteBudget());
		view.getBtnXemChiTiet().addActionListener(e -> viewBudgetDetail());
	}
	private void loadBudgets() {
		view.clearTable();
		List<Budget> budgets = budgetService.getBudgetsByUser(currentUser.getId());
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		for (Budget budget : budgets) {
			double remaining = budget.getLimitAmount() - budget.getCurrentSpent();
			String status = budget.isExceeded() ? "⚠️ VƯỢT HẠN" : "✓ Bình thường";
			view.addBudgetRow(
				budget.getId(),
				budget.getCategory().getName(),
				String.format("%.2f", budget.getLimitAmount()),
				String.format("%.2f", budget.getCurrentSpent()),
				String.format("%.2f", remaining),
				status,
				budget.getStartDate().format(formatter),
				budget.getEndDate().format(formatter)
			);
		}
	}
	private void openAddBudgetDialog() {
		JDialog dialog = new JDialog();
		dialog.setTitle("Thêm Ngân Sách Mới");
		dialog.setSize(400, 280);
		dialog.setLocationRelativeTo(view);
		dialog.setModal(true);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;
		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Danh Mục:"), gbc);
		String[] categories = { "Ăn uống", "Giao thông", "Giải trí", "Mua sắm", "Khác" };
		JComboBox<String> cmbCategory = new JComboBox<>(categories);
		gbc.gridx = 1;
		panel.add(cmbCategory, gbc);
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Hạn Mức:"), gbc);
		JTextField txtLimit = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtLimit, gbc);
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(new JLabel("Từ Ngày (dd/MM/yyyy):"), gbc);
		JTextField txtStartDate = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtStartDate, gbc);
		gbc.gridx = 0;
		gbc.gridy = 3;
		panel.add(new JLabel("Đến Ngày (dd/MM/yyyy):"), gbc);
		JTextField txtEndDate = new JTextField(20);
		gbc.gridx = 1;
		panel.add(txtEndDate, gbc);
		JButton btnOk = new JButton("Lưu");
		JButton btnCancel = new JButton("Hủy");
		btnOk.addActionListener(e -> {
			try {
				String categoryName = (String) cmbCategory.getSelectedItem();
				double limit = Double.parseDouble(txtLimit.getText());
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
				LocalDate startDate = LocalDate.parse(txtStartDate.getText(), formatter);
				LocalDate endDate = LocalDate.parse(txtEndDate.getText(), formatter);
				if (limit <= 0) {
					JOptionPane.showMessageDialog(dialog, "Hạn mức phải lớn hơn 0");
					return;
				}
				if (startDate.isAfter(endDate)) {
					JOptionPane.showMessageDialog(dialog, "Từ ngày phải trước đến ngày");
					return;
				}
				Category category = new Category("cat-" + System.currentTimeMillis(), categoryName,
						enums.CategoryType.EXPENSE);
				budgetService.setBudget(currentUser.getId(), category, limit, startDate, endDate);
				JOptionPane.showMessageDialog(dialog, "Thêm ngân sách thành công!");
				loadBudgets();
				dialog.dispose();
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(dialog, "Dữ liệu không hợp lệ: " + ex.getMessage());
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
		dialog.add(panel, BorderLayout.CENTER);
		dialog.getRootPane().setDefaultButton(btnOk);
		btnOk.setFocusable(true);
		btnOk.requestFocusInWindow();
		dialog.setVisible(true);
	}
	private void openEditBudgetDialog() {
		String budgetId = view.getSelectedBudgetId();
		if (budgetId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn ngân sách");
			return;
		}
		List<Budget> budgets = budgetService.getBudgetsByUser(currentUser.getId());
		Budget budget = budgets.stream().filter(b -> b.getId().equals(budgetId)).findFirst().orElse(null);
		if (budget == null) {
			JOptionPane.showMessageDialog(view, "Ngân sách không tồn tại");
			return;
		}
		JDialog dialog = new JDialog();
		dialog.setTitle("Sửa Ngân Sách");
		dialog.setSize(350, 220);
		dialog.setLocationRelativeTo(view);
		dialog.setModal(true);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.gridx = 0;
		gbc.gridy = 0;
		panel.add(new JLabel("Danh Mục:"), gbc);
		JLabel lblCategory = new JLabel(budget.getCategory().getName());
		gbc.gridx = 1;
		panel.add(lblCategory, gbc);
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(new JLabel("Hạn Mức Mới:"), gbc);
		JTextField txtLimit = new JTextField(String.format("%.2f", budget.getLimitAmount()), 20);
		gbc.gridx = 1;
		panel.add(txtLimit, gbc);
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(new JLabel("Đã Chi Tiêu:"), gbc);
		JTextField txtSpent = new JTextField(String.format("%.2f", budget.getCurrentSpent()), 20);
		gbc.gridx = 1;
		panel.add(txtSpent, gbc);
		JButton btnOk = new JButton("Lưu");
		JButton btnCancel = new JButton("Hủy");
		btnOk.addActionListener(e -> {
			try {
				double newLimit = Double.parseDouble(txtLimit.getText());
				double newSpent = Double.parseDouble(txtSpent.getText());
				if (newLimit <= 0) {
					JOptionPane.showMessageDialog(dialog, "Hạn mức phải lớn hơn 0");
					return;
				}
				if (newSpent < 0) {
					JOptionPane.showMessageDialog(dialog, "Đã chi tiêu phải lớn hơn hoặc bằng 0");
					return;
				}
				budget.setLimitAmount(newLimit);
				budget.setCurrentSpent(newSpent);
				JOptionPane.showMessageDialog(dialog, "Cập nhật ngân sách thành công!");
				loadBudgets();
				dialog.dispose();
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(dialog, "Hạn mức không hợp lệ");
			}
		});
		btnCancel.addActionListener(e -> dialog.dispose());
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.gridwidth = 2;
		JPanel btnPanel = new JPanel();
		btnPanel.add(btnOk);
		btnPanel.add(btnCancel);
		panel.add(btnPanel, gbc);
		dialog.add(panel, BorderLayout.CENTER);
		dialog.getRootPane().setDefaultButton(btnOk);
		btnOk.setFocusable(true);
		btnOk.requestFocusInWindow();
		dialog.setVisible(true);
	}
	private void deleteBudget() {
		String budgetId = view.getSelectedBudgetId();
		if (budgetId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn ngân sách");
			return;
		}
		int confirm = JOptionPane.showConfirmDialog(view, "Bạn có chắc muốn xóa ngân sách này?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);
		if (confirm == JOptionPane.YES_OPTION) {
			List<Budget> budgets = budgetService.getBudgetsByUser(currentUser.getId());
			budgets.removeIf(b -> b.getId().equals(budgetId));
			JOptionPane.showMessageDialog(view, "Xóa ngân sách thành công!");
			loadBudgets();
		}
	}
	private void viewBudgetDetail() {
		String budgetId = view.getSelectedBudgetId();
		if (budgetId == null) {
			JOptionPane.showMessageDialog(view, "Vui lòng chọn ngân sách");
			return;
		}
		List<Budget> budgets = budgetService.getBudgetsByUser(currentUser.getId());
		Budget budget = budgets.stream().filter(b -> b.getId().equals(budgetId)).findFirst().orElse(null);
		if (budget != null) {
			double remaining = budget.getLimitAmount() - budget.getCurrentSpent();
			String message = String.format(
				"Danh Mục: %s\nHạn Mức: %.2f\nĐã Chi Tiêu: %.2f\nCòn Lại: %.2f\nTình Trạng: %s",
				budget.getCategory().getName(),
				budget.getLimitAmount(),
				budget.getCurrentSpent(),
				remaining,
				budget.isExceeded() ? "⚠️ ĐÃ VƯỢT HẠN" : "✓ Bình thường"
			);
			JOptionPane.showMessageDialog(view, message, "Chi Tiết Ngân Sách", JOptionPane.INFORMATION_MESSAGE);
		}
	}
}
