package view;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
public class LoginFrame extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JButton btnLogin;
	private JButton btnRegister;
	private JButton btnExit;
	public LoginFrame() {
		initComponents();
	}
	private void initComponents() {
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(500, 350);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel panel = new JPanel();
		panel.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		JLabel labelLogin = new JLabel("Login");
		labelLogin.setFont(new Font("Arial", Font.BOLD, 22));
		JPanel panelTitle = new JPanel();
		panelTitle.add(labelLogin);
		JLabel labelUserName = new JLabel("Tên đăng nhập");
		JLabel labelPassword = new JLabel("Nhập mật khẩu");
		txtUsername = new JTextField(15);
		txtPassword = new JPasswordField(15);
		btnLogin = new JButton("Đăng nhập");
		btnRegister = new JButton("Đăng ký");
		btnExit = new JButton("Thoát");
		JPanel panelBtn = new JPanel(new FlowLayout());
		panelBtn.add(btnLogin);
		panelBtn.add(btnExit);
		panelBtn.add(btnRegister);
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		panel.add(panelTitle, gbc);
		gbc.gridwidth = 1;
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(labelUserName, gbc);
		gbc.gridx = 1;
		panel.add(txtUsername, gbc);
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(labelPassword, gbc);
		gbc.gridx = 1;
		panel.add(txtPassword, gbc);
		gbc.gridx = 0;
		gbc.gridy = 3;
		gbc.gridwidth = 2;
		panel.add(panelBtn, gbc);
		getContentPane().add(panel);
	}
	public String getUsername() {
		return txtUsername.getText().trim();
	}
	public String getPassword() {
		return String.valueOf(txtPassword.getPassword());
	}
	public JButton getBtnLogin() {
		return btnLogin;
	}
	public JButton getBtnRegister() {
		return btnRegister;
	}
	public JButton getBtnExit() {
		return btnExit;
	}
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}
	public void clearFields() {
		txtUsername.setText("");
		txtPassword.setText("");
	}
}
