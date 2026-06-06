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
public class BudgetPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private static final Color COLOR_BG_MAIN = new Color(241, 245, 249);
	private JTable tblBudgets;
	private DefaultTableModel tableModel;
	private JButton btnThemNganSach;
	private JButton btnSuaNganSach;
	private JButton btnXoaNganSach;
	private JButton btnXemChiTiet;
	public BudgetPanel() {
		initComponents();
	}
	private void initComponents() {
		setLayout(new BorderLayout(10, 10));
		setBackground(COLOR_BG_MAIN);
		JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
		panelBtn.setBackground(Color.WHITE);
		btnThemNganSach = new JButton("➕ Thêm Ngân Sách");
		btnSuaNganSach = new JButton("✎ Sửa");
		btnXoaNganSach = new JButton("🗑 Xóa");
		btnXemChiTiet = new JButton("👁 Xem Chi Tiết");
		for (JButton btn : new JButton[] { btnThemNganSach, btnSuaNganSach, btnXoaNganSach, btnXemChiTiet }) {
			btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
			btn.setFocusPainted(false);
			btn.setEnabled(true);
			btn.setFocusable(true);
			panelBtn.add(btn);
		}
		add(panelBtn, BorderLayout.NORTH);
		String[] columnNames = { "ID", "Danh Mục", "Hạn Mức", "Đã Chi Tiêu", "Còn Lại", "Tình Trạng", "Từ Ngày", "Đến Ngày" };
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblBudgets = new JTable(tableModel);
		tblBudgets.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tblBudgets.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tblBudgets.setRowHeight(25);
		JScrollPane scrollPane = new JScrollPane(tblBudgets);
		scrollPane.setPreferredSize(new Dimension(0, 400));
		add(scrollPane, BorderLayout.CENTER);
	}
	public void addBudgetRow(String id, String category, String limit, String spent, String remaining, String status, 
			String startDate, String endDate) {
		tableModel.addRow(new Object[] { id, category, limit, spent, remaining, status, startDate, endDate });
	}
	public void clearTable() {
		tableModel.setRowCount(0);
	}
	public int getSelectedRow() {
		return tblBudgets.getSelectedRow();
	}
	public String getSelectedBudgetId() {
		int row = getSelectedRow();
		if (row >= 0) {
			return (String) tableModel.getValueAt(row, 0);
		}
		return null;
	}
	public JButton getBtnThemNganSach() {
		return btnThemNganSach;
	}
	public JButton getBtnSuaNganSach() {
		return btnSuaNganSach;
	}
	public JButton getBtnXoaNganSach() {
		return btnXoaNganSach;
	}
	public JButton getBtnXemChiTiet() {
		return btnXemChiTiet;
	}
	public JTable getTable() {
		return tblBudgets;
	}
	public DefaultTableModel getTableModel() {
		return tableModel;
	}
}
