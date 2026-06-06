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
public class RegisterFrame extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JLabel labelUserName, labelPassword, labelConfirmPassword;
	private JTextField txtUserName;
	private JPasswordField txtPassword, txtConfirmPassword;
	private JButton btnRegister, btnLogin, btnExit;
	public RegisterFrame() {
		initComponents();
	}
	private void initComponents() {
		setTitle("Đăng ký");
		setSize(500, 300);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel panel = new JPanel();
		panel.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		JLabel labelTilte = new JLabel("Đăng ký");
		labelTilte.setFont(new Font("Arial", Font.BOLD, 18));
		JPanel panelTitle = new JPanel();
		panelTitle.add(labelTilte);
		labelUserName = new JLabel("Tên đăng ký");
		labelPassword = new JLabel("Nhập mật khẩu");
		labelConfirmPassword = new JLabel("Nhập lại mật khẩu");
		txtUserName = new JTextField(15);
		txtPassword = new JPasswordField(15);
		txtConfirmPassword = new JPasswordField(15);
		btnLogin = new JButton("Đăng nhập");
		btnRegister = new JButton("Đăng ký");
		btnExit = new JButton("Thoát");
		JPanel panelBtn = new JPanel(new FlowLayout());
		panelBtn.add(btnRegister);
		panelBtn.add(btnLogin);
		panelBtn.add(btnExit);
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 2;
		panel.add(panelTitle, gbc);
		gbc.gridwidth = 1;
		gbc.gridx = 0;
		gbc.gridy = 1;
		panel.add(labelUserName, gbc);
		gbc.gridx = 1;
		panel.add(txtUserName, gbc);
		gbc.gridx = 0;
		gbc.gridy = 2;
		panel.add(labelPassword, gbc);
		gbc.gridx = 1;
		panel.add(txtPassword, gbc);
		gbc.gridx = 0;
		gbc.gridy = 3;
		panel.add(labelConfirmPassword, gbc);
		gbc.gridx = 1;
		panel.add(txtConfirmPassword, gbc);
		gbc.gridx = 0;
		gbc.gridy = 4;
		gbc.gridwidth = 2;
		panel.add(panelBtn, gbc);
		getContentPane().add(panel);
	}
	public String getUserName() {
		return txtUserName.getText().trim();
	}
	public String getPassword() {
		return String.valueOf(txtPassword.getPassword());
	}
	public String getConfirmPassword() {
		return String.valueOf(txtConfirmPassword.getPassword());
	}
	public JButton getBtnRegister() {
		return btnRegister;
	}
	public void clearFields() {
		txtUserName.setText("");
		txtPassword.setText("");
		txtConfirmPassword.setText("");
	}
	public JButton getBtnLogin() {
		return btnLogin;
	}
	public JButton getBtnExit() {
		return btnExit;
	}
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}
	public void clearField() {
		txtUserName.setText("");
		txtPassword.setText("");
		txtConfirmPassword.setText("");
	}
	public void closeForm() {
		dispose();
	}
}
