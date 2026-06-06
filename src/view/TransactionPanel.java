package view;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
public class TransactionPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private static final Color COLOR_BG_MAIN = new Color(241, 245, 249);
	private JTable tblTransactions;
	private DefaultTableModel tableModel;
	private JButton btnThemGiaoDich;
	private JButton btnXoaGiaoDich;
	private JComboBox<AccountItem> cmbAccount;
	public TransactionPanel() {
		initComponents();
	}
	private void initComponents() {
		setLayout(new BorderLayout(10, 10));
		setBackground(COLOR_BG_MAIN);
		JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
		panelTop.setBackground(Color.WHITE);
		panelTop.add(new JLabel("Chọn Tài Khoản:"));
		cmbAccount = new JComboBox<>();
		cmbAccount.setPreferredSize(new Dimension(200, 30));
		panelTop.add(cmbAccount);
		btnThemGiaoDich = new JButton("➕ Thêm Giao Dịch");
		btnXoaGiaoDich = new JButton("🗑 Xóa");
		btnThemGiaoDich.setEnabled(true);
		btnThemGiaoDich.setFocusable(true);
		btnXoaGiaoDich.setEnabled(true);
		btnXoaGiaoDich.setFocusable(true);
		panelTop.add(btnThemGiaoDich);
		panelTop.add(btnXoaGiaoDich);
		add(panelTop, BorderLayout.NORTH);
		String[] columnNames = { "ID", "Loại", "Danh Mục", "Số Tiền", "Ghi Chú", "Thời Gian" };
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblTransactions = new JTable(tableModel);
		tblTransactions.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tblTransactions.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tblTransactions.setRowHeight(25);
		JScrollPane scrollPane = new JScrollPane(tblTransactions);
		scrollPane.setPreferredSize(new Dimension(0, 400));
		add(scrollPane, BorderLayout.CENTER);
	}
	public void addAccountToCombo(String id, String name) {
		cmbAccount.addItem(new AccountItem(id, name));
	}
	public void clearAccountCombo() {
		cmbAccount.removeAllItems();
	}
	public String getSelectedAccountId() {
		AccountItem selected = (AccountItem) cmbAccount.getSelectedItem();
		if (selected != null) {
			return selected.getId();
		}
		return null;
	}
	private static class AccountItem {
		private final String id;
		private final String name;
		public AccountItem(String id, String name) {
			this.id = id;
		this.name = name;
		}
		public String getId() {
			return id;
		}
		@Override
		public String toString() {
			return name;
		}
	}
	public void addTransactionRow(String id, String type, String category, String amount, String note, String time) {
		tableModel.addRow(new Object[] { id, type, category, amount, note, time });
	}
	public void clearTable() {
		tableModel.setRowCount(0);
	}
	public int getSelectedRow() {
		return tblTransactions.getSelectedRow();
	}
	public String getSelectedTransactionId() {
		int row = getSelectedRow();
		if (row >= 0) {
			return (String) tableModel.getValueAt(row, 0);
		}
		return null;
	}
	public JButton getBtnThemGiaoDich() {
		return btnThemGiaoDich;
	}
	public JButton getBtnXoaGiaoDich() {
		return btnXoaGiaoDich;
	}
	public JComboBox<AccountItem> getCmbAccount() {
		return cmbAccount;
	}
	public JTable getTable() {
		return tblTransactions;
	}
	public DefaultTableModel getTableModel() {
		return tableModel;
	}
}
