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
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;

public class Login  extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JFrame frame;
	private JTextField txtusername;
	private JPasswordField txtpass;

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
		frame.getContentPane().setBackground(new Color(240, 248, 255));
		frame.setBounds(100, 100, 473, 434);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 127, 80));
		panel.setBounds(28, 32, 400, 326);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel UserN = new JLabel("UserName");
		UserN.setFont(new Font("Tahoma", Font.PLAIN, 19));
		UserN.setBackground(new Color(255, 127, 80));
		UserN.setForeground(Color.YELLOW);
		UserN.setBounds(51, 125, 93, 42);
		panel.add(UserN);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setForeground(Color.YELLOW);
		lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPassword.setBackground(new Color(255, 127, 80));
		lblPassword.setBounds(51, 175, 93, 42);
		panel.add(lblPassword);
		
		txtusername = new JTextField();
		txtusername.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		txtusername.setBounds(154, 136, 153, 29);
		panel.add(txtusername);
		txtusername.setColumns(10);
		
		JButton btnNewButton = new JButton("Login");   // Gumagawa ng Login button
		btnNewButton.addActionListener(new ActionListener() {      /* 👉 Naglalagay ng event listener sa button.
			Ibig sabihin: kapag na-click ang button, tatakbo ang code sa loob ng actionPerformed. */
			
			public void actionPerformed(ActionEvent e) {   /* 👉 Ito ang method na automatic na tinatawag kapag na-click ang button. Dito nangyayari ang login checking. */
				
				String Username = txtusername.getText();  // Kinukuha ang input na username
				String Pass = new String(txtpass.getPassword());    // Kinukuha ang input na password
				
				if(Username.equals("John") && Pass.equals("123")) {     // Condition: chine-check kung tama ang login
				Main m = new Main();  // Gumagawa ng bagong Main window
				m.setVisible(true);    // Ipinapakita ang Main window
				// Hide login frame
				Login.this.setVisible(false);    // Itinatago ang Login window
				
				} else {   // Kapag mali ang username o password
					JOptionPane.showMessageDialog(Login.this, "Username or password do not match",   
							"Message",
							JOptionPane.ERROR_MESSAGE);   // 👉 Nagpapakita ng error dialog kapag mali ang login.
					 txtusername.setText("");    // Nililinis ang username field
					 txtpass.setText("");  // Nililinis ang password field
					 txtusername.requestFocus();   // Ibinabalik ang cursor sa username field
				}
			}
			
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setBackground(new Color(240, 255, 240));
		btnNewButton.setBounds(171, 257, 89, 29);
		panel.add(btnNewButton);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.setForeground(Color.BLACK);
		btnCancel.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnCancel.setBackground(new Color(240, 248, 255));
		btnCancel.setBounds(270, 257, 89, 29);
		panel.add(btnCancel);
		
		JLabel lblNewLabel = new JLabel("LIBRARY");
		lblNewLabel.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel.setForeground(new Color(211, 211, 211));
		lblNewLabel.setBackground(new Color(100, 149, 237));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblNewLabel.setBounds(123, 39, 106, 42);
		panel.add(lblNewLabel);
		
		JLabel lblManagementSystem = new JLabel("MANAGEMENT SYSTEM");
		lblManagementSystem.setVerticalAlignment(SwingConstants.TOP);
		lblManagementSystem.setForeground(new Color(211, 211, 211));
		lblManagementSystem.setFont(new Font("Tempus Sans ITC", Font.BOLD, 18));
		lblManagementSystem.setBackground(new Color(240, 248, 255));
		lblManagementSystem.setBounds(123, 77, 224, 35);
		panel.add(lblManagementSystem);
		
		txtpass = new JPasswordField();
		txtpass.setBounds(154, 188, 153, 29);
		panel.add(txtpass);
	}
}
