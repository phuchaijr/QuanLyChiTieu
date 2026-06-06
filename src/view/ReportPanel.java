package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class ReportPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private static final Color COLOR_BG_MAIN = new Color(241, 245, 249);
	private static final Color COLOR_CARD_BG = Color.WHITE;

	private JTextField txtFromDate;
	private JTextField txtToDate;
	private JButton btnLoc;
	private JButton btnXuatBaoCao;
	private JButton btnSwitchChart;

	private JLabel lblTotalIncome;
	private JLabel lblTotalExpense;
	private JLabel lblBalance;

	private JTable tblReport;
	private DefaultTableModel tableModel;
	private JTable tblMonth;
	private DefaultTableModel monthTableModel;
	private JTable tblBudget;
	private DefaultTableModel budgetTableModel;

	private ChartPanel chartPanel;

	public ReportPanel() {
		initComponents();
	}

	private void initComponents() {
		setLayout(new BorderLayout(10, 10));
		setBackground(COLOR_BG_MAIN);

		JPanel panelFilter = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
		panelFilter.setBackground(Color.WHITE);
		panelFilter.add(new JLabel("Từ Ngày:"));
		txtFromDate = new JTextField("01/01/2024", 12);
		panelFilter.add(txtFromDate);
		panelFilter.add(new JLabel("Đến Ngày:"));
		txtToDate = new JTextField("31/12/2024", 12);
		panelFilter.add(txtToDate);
		btnLoc = new JButton("🔍 Lọc");
		panelFilter.add(btnLoc);
		btnXuatBaoCao = new JButton("📊 Xuất Báo Cáo");
		panelFilter.add(btnXuatBaoCao);
		btnSwitchChart = new JButton("🔄 Chuyển Biểu Đồ");
		panelFilter.add(btnSwitchChart);
		add(panelFilter, BorderLayout.NORTH);

		JPanel panelStats = new JPanel(new GridLayout(1, 3, 10, 0));
		panelStats.setBackground(COLOR_BG_MAIN);
		panelStats.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelStats.add(createStatCard("💰 Tổng Thu Nhập", "0.00 VND", new Color(76, 175, 80)));
		panelStats.add(createStatCard("💸 Tổng Chi Tiêu", "0.00 VND", new Color(244, 67, 54)));
		panelStats.add(createStatCard("💳 Số Dư", "0.00 VND", new Color(33, 150, 243)));

		String[] columnNames = { "Danh Mục", "Chi Tiêu", "Phần Trăm" };
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblReport = new JTable(tableModel);
		tblReport.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tblReport.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tblReport.setRowHeight(24);
		JScrollPane reportScroll = new JScrollPane(tblReport);

		monthTableModel = new DefaultTableModel(new String[] { "Tháng", "Thu Nhập", "Chi Tiêu", "Số Dư" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblMonth = new JTable(monthTableModel);
		tblMonth.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tblMonth.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tblMonth.setRowHeight(24);
		JScrollPane monthScroll = new JScrollPane(tblMonth);

		budgetTableModel = new DefaultTableModel(new String[] { "Danh Mục", "Hạn Mức", "Đã Chi Tiêu", "Còn Lại", "Trạng Thái" }, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tblBudget = new JTable(budgetTableModel);
		tblBudget.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tblBudget.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tblBudget.setRowHeight(24);
		JScrollPane budgetScroll = new JScrollPane(tblBudget);

		JTabbedPane tabbedPane = new JTabbedPane();
		tabbedPane.addTab("Theo Danh Mục", reportScroll);
		tabbedPane.addTab("Theo Tháng", monthScroll);
		tabbedPane.addTab("Ngân Sách", budgetScroll);

		chartPanel = new ChartPanel();
		chartPanel.setBackground(Color.WHITE);
		chartPanel.setPreferredSize(new java.awt.Dimension(360, 0));

		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tabbedPane, chartPanel);
		splitPane.setResizeWeight(0.7);
		splitPane.setBorder(BorderFactory.createEmptyBorder());

		JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
		centerPanel.setBackground(COLOR_BG_MAIN);
		centerPanel.add(panelStats, BorderLayout.NORTH);
		centerPanel.add(splitPane, BorderLayout.CENTER);
		add(centerPanel, BorderLayout.CENTER);
	}

	private JPanel createStatCard(String title, String value, Color color) {
		JPanel card = new JPanel(new BorderLayout());
		card.setBackground(COLOR_CARD_BG);
		card.setBorder(BorderFactory.createLineBorder(color, 2));
		JLabel lblTitle = new JLabel(title);
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
		lblTitle.setForeground(color);
		JLabel lblValue = new JLabel(value, SwingConstants.CENTER);
		lblValue.setFont(new Font("Segoe UI", Font.BOLD, 18));
		lblValue.setForeground(color);
		card.add(lblTitle, BorderLayout.NORTH);
		card.add(lblValue, BorderLayout.CENTER);
		if ("💰 Tổng Thu Nhập".equals(title)) {
			lblTotalIncome = lblValue;
		} else if ("💸 Tổng Chi Tiêu".equals(title)) {
			lblTotalExpense = lblValue;
		} else if ("💳 Số Dư".equals(title)) {
			lblBalance = lblValue;
		}
		return card;
	}

	public void clearTable() {
		tableModel.setRowCount(0);
	}

	public void addReportRow(String category, String amount, String percentage) {
		tableModel.addRow(new Object[] { category, amount, percentage });
	}

	public void clearMonthTable() {
		monthTableModel.setRowCount(0);
	}

	public void addMonthRow(String month, String income, String expense, String balance) {
		monthTableModel.addRow(new Object[] { month, income, expense, balance });
	}

	public void clearBudgetTable() {
		budgetTableModel.setRowCount(0);
	}

	public void addBudgetRow(String category, String limit, String spent, String remaining, String status) {
		budgetTableModel.addRow(new Object[] { category, limit, spent, remaining, status });
	}

	public void setChartData(Map<String, Double> data) {
		chartPanel.setData(data);
	}

	public void switchChartMode() {
		chartPanel.toggleMode();
	}

	public JButton getBtnXuatBaoCao() {
		return btnXuatBaoCao;
	}

	public JButton getBtnSwitchChart() {
		return btnSwitchChart;
	}

	public JButton getBtnLoc() {
		return btnLoc;
	}

	public String getFromDate() {
		return txtFromDate.getText().trim();
	}

	public String getToDate() {
		return txtToDate.getText().trim();
	}

	public void setTotalIncomeLabel(String value) {
		if (lblTotalIncome != null) {
			lblTotalIncome.setText(value);
		}
	}

	public void setTotalExpenseLabel(String value) {
		if (lblTotalExpense != null) {
			lblTotalExpense.setText(value);
		}
	}

	public void setBalanceLabel(String value) {
		if (lblBalance != null) {
			lblBalance.setText(value);
		}
	}
}