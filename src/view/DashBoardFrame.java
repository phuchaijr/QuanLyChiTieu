package view;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
public class DashBoardFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	private static final Color COLOR_SIDEBAR = new Color(30, 41, 59);
	private static final Color COLOR_BG_MAIN = new Color(241, 245, 249);
	private static final Color COLOR_TEXT_DARK = new Color(15, 23, 42);
	private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139);
	private static final Color COLOR_SIDEBAR_HOVER = new Color(51, 65, 85);
	private JLabel lblTieuDe;
	private JButton btnTaiKhoan, btnGiaoDich, btnNganSach, btnBaoCao, btnDangXuat;
	private JPanel contentPanel;
	private CardLayout cardLayout;
	public DashBoardFrame(String username) {
		initComponents(username);
	}
	private void initComponents(String username) {
		setTitle("Hệ Thống Quản Lý Chi Tiêu Cá Nhân");
		setSize(1100, 700);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		add(buildSidebar(username), BorderLayout.WEST);
		add(buildMain(username), BorderLayout.CENTER);
	}
	private JPanel buildSidebar(String username) {
		JPanel sidebar = new JPanel(new BorderLayout());
		sidebar.setBackground(COLOR_SIDEBAR);
		sidebar.setPreferredSize(new Dimension(240, 0));
		JLabel lblHello = new JLabel("Xin chào, " + username, SwingConstants.CENTER);
		lblHello.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblHello.setForeground(Color.WHITE);
		lblHello.setBorder(new EmptyBorder(28, 10, 28, 10));
		sidebar.add(lblHello, BorderLayout.NORTH);
		btnTaiKhoan = createNavBtn("Tài khoản");
		btnGiaoDich = createNavBtn("Giao dịch");
		btnNganSach = createNavBtn("Ngân sách");
		btnBaoCao = createNavBtn("Báo cáo");
		JPanel menu = new JPanel(new GridLayout(4, 1, 0, 6));
		menu.setBackground(COLOR_SIDEBAR);
		menu.setBorder(new EmptyBorder(10, 12, 10, 12));
		menu.add(btnTaiKhoan);
		menu.add(btnGiaoDich);
		menu.add(btnNganSach);
		menu.add(btnBaoCao);
		sidebar.add(menu, BorderLayout.CENTER);
		btnDangXuat = createNavBtn("Đăng xuất");
		btnDangXuat.setForeground(new Color(252, 165, 165));
		JPanel bottom = new JPanel(new BorderLayout());
		bottom.setBackground(COLOR_SIDEBAR);
		bottom.setBorder(new EmptyBorder(10, 12, 16, 12));
		bottom.add(btnDangXuat, BorderLayout.SOUTH);
		sidebar.add(bottom, BorderLayout.SOUTH);
		return sidebar;
	}
	private JPanel buildMain(String username) {
		JPanel main = new JPanel(new BorderLayout());
		main.setBackground(COLOR_BG_MAIN);
		JPanel header = new JPanel(new BorderLayout());
		header.setBackground(Color.WHITE);
		header.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 232, 240)),
				new EmptyBorder(18, 36, 18, 36)));
		lblTieuDe = new JLabel("Tổng Quan");
		lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblTieuDe.setForeground(COLOR_TEXT_DARK);
		JLabel lblUser = new JLabel(username);
		lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		lblUser.setForeground(COLOR_TEXT_MUTED);
		header.add(lblTieuDe, BorderLayout.WEST);
		header.add(lblUser, BorderLayout.EAST);
		main.add(header, BorderLayout.NORTH);
		cardLayout = new CardLayout();
		contentPanel = new JPanel(cardLayout);
		contentPanel.setBackground(COLOR_BG_MAIN);
		contentPanel.setBorder(new EmptyBorder(24, 36, 24, 36));
		contentPanel.add(createPlaceholder("TRANG_CHU"), "TRANG_CHU");
		contentPanel.add(createPlaceholder("TAI_KHOAN"), "TAI_KHOAN");
		contentPanel.add(createPlaceholder("GIAO_DICH"), "GIAO_DICH");
		contentPanel.add(createPlaceholder("NGAN_SACH"), "NGAN_SACH");
		contentPanel.add(createPlaceholder("BAO_CAO"), "BAO_CAO");
		main.add(contentPanel, BorderLayout.CENTER);
		return main;
	}
	private JButton createNavBtn(String text) {
		JButton btn = new JButton("  " + text);
		btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		btn.setForeground(Color.WHITE);
		btn.setBackground(COLOR_SIDEBAR);
		btn.setHorizontalAlignment(SwingConstants.LEFT);
		btn.setFocusPainted(false);
		btn.setBorderPainted(false);
		btn.setBorder(new EmptyBorder(11, 16, 11, 16));
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btn.setBackground(COLOR_SIDEBAR_HOVER);
			}
			@Override
			public void mouseExited(MouseEvent e) {
				btn.setBackground(COLOR_SIDEBAR);
			}
		});
		return btn;
	}
	private JPanel createPlaceholder(String key) {
		JPanel panel = new JPanel(new BorderLayout());
		panel.setName(key);
		panel.setBackground(COLOR_BG_MAIN);
		JLabel lblLoading = new JLabel("Đang tải dữ liệu của " + key + "...", SwingConstants.CENTER);
		lblLoading.setForeground(COLOR_TEXT_MUTED);
		panel.add(lblLoading, BorderLayout.CENTER);
		return panel;
	}
	private Component getComponentByKey(String key) {
		for (Component c : contentPanel.getComponents()) {
			if (key.equals(c.getName())) {
				return c;
			}
		}
		return null;
	}
	public void registerPanel(String key, JPanel panel) {
		Component oldComponent = getComponentByKey(key);
		if (oldComponent != null) {
			contentPanel.remove(oldComponent);
		}
		panel.setName(key);
		contentPanel.add(panel, key);
		contentPanel.revalidate();
		contentPanel.repaint();
	}
	public void showCard(String key) {
		cardLayout.show(contentPanel, key);
	}
	public void setHeaderTitle(String title) {
		lblTieuDe.setText(title);
	}
	public void showMessage(String msg) {
		JOptionPane.showMessageDialog(this, msg);
	}
	public JButton getBtnTaiKhoan() {
		return btnTaiKhoan;
	}
	public JButton getBtnGiaoDich() {
		return btnGiaoDich;
	}
	public JButton getBtnNganSach() {
		return btnNganSach;
	}
	public JButton getBtnBaoCao() {
		return btnBaoCao;
	}
	public JButton getBtnDangXuat() {
		return btnDangXuat;
	}
}
