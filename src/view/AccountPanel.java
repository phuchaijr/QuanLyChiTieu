package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class AccountPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private static final Color COLOR_BG_MAIN = new Color(241, 245, 249);
	private static final Color COLOR_TEXT_DARK = new Color(15, 23, 42);
	private JTable tblAccounts;
	private DefaultTableModel tableModel;
	private JButton btnThemTaiKhoan;
	private JButton btnSuaTaiKhoan;
	private JButton btnXoaTaiKhoan;
	private JButton btnXemChiTiet;

	public AccountPanel() {
		initComponents();
	}

	private void initComponents() {
		setLayout(new BorderLayout(10, 10));
		setBackground(COLOR_BG_MAIN);
		JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
		panelBtn.setBackground(Color.WHITE);
		btnThemTaiKhoan = new JButton(" Thêm Tài Khoản");
		btnSuaTaiKhoan = new JButton(" Sửa");
		btnXoaTaiKhoan = new JButton(" Xóa");
		btnXemChiTiet = new JButton(" Xem Chi Tiết");
		for (JButton btn : new JButton[] { btnThemTaiKhoan, btnSuaTaiKhoan, btnXoaTaiKhoan, btnXemChiTiet }) {
			btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
			btn.setFocusPainted(false);
			btn.setEnabled(true);
			btn.setFocusable(true);
			panelBtn.add(btn);
		}
		add(panelBtn, BorderLayout.NORTH);
		String[] columnNames = { "ID", "Tên Tài Khoản", "Loại", "Số Dư", "Ngân Hàng", "Số Điện Thoại" };
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblAccounts = new JTable(tableModel);
		tblAccounts.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tblAccounts.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tblAccounts.setRowHeight(25);
		JScrollPane scrollPane = new JScrollPane(tblAccounts);
		scrollPane.setPreferredSize(new Dimension(0, 400));
		add(scrollPane, BorderLayout.CENTER);
	}

	public void addAccountRow(String id, String name, String type, String balance, String bank, String phone) {
		tableModel.addRow(new Object[] { id, name, type, balance, bank, phone });
	}

	public void clearTable() {
		tableModel.setRowCount(0);
	}

	public int getSelectedRow() {
		return tblAccounts.getSelectedRow();
	}

	public String getSelectedAccountId() {
		int row = getSelectedRow();
		if (row >= 0) {
			return (String) tableModel.getValueAt(row, 0);
		}
		return null;
	}

	public JButton getBtnThemTaiKhoan() {
		return btnThemTaiKhoan;
	}

	public JButton getBtnSuaTaiKhoan() {
		return btnSuaTaiKhoan;
	}

	public JButton getBtnXoaTaiKhoan() {
		return btnXoaTaiKhoan;
	}

	public JButton getBtnXemChiTiet() {
		return btnXemChiTiet;
	}

	public JTable getTable() {
		return tblAccounts;
	}

	public DefaultTableModel getTableModel() {
		return tableModel;
	}
}
