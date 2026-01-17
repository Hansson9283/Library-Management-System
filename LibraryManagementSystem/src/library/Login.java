package library;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Login {

	private JFrame frame;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login window = new Login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Login() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 473, 434);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 127, 80));
		panel.setBounds(28, 32, 400, 326);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel UserN = new JLabel("UserName");
		UserN.setFont(new Font("Tahoma", Font.PLAIN, 17));
		UserN.setBackground(new Color(255, 127, 80));
		UserN.setForeground(Color.YELLOW);
		UserN.setBounds(51, 109, 81, 42);
		panel.add(UserN);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setForeground(Color.YELLOW);
		lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblPassword.setBackground(new Color(255, 127, 80));
		lblPassword.setBounds(51, 163, 81, 42);
		panel.add(lblPassword);
		
		textField = new JTextField();
		textField.setBounds(154, 123, 153, 20);
		panel.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(154, 177, 153, 20);
		panel.add(textField_1);
	}
}
