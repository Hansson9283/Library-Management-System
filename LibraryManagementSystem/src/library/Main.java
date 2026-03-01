package library;

import java.awt.EventQueue;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import javax.swing.UIManager;
import java.awt.Component;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel jpanel_Menu;  // ito nilagay ko
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Main() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 845, 633);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 4, 833, 579);
		contentPane.add(panel);
		panel.setLayout(null);
		
		jpanel_Menu = new JPanel();
		jpanel_Menu.setBackground(new Color(95, 158, 160));
		jpanel_Menu.setBounds(2, 91, 200, 497);
		panel.add(jpanel_Menu);
		jpanel_Menu.setLayout(null);
		
		JLabel lblNewLabel_4 = new JLabel("BOOKS");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_4.setForeground(new Color(255, 255, 255));
		lblNewLabel_4.setBounds(26, 11, 102, 38);
		jpanel_Menu.add(lblNewLabel_4);
		
		JButton btnNewButton = new JButton("add books");
		btnNewButton.setBackground(SystemColor.activeCaption);
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setBounds(42, 48, 120, 30);
		jpanel_Menu.add(btnNewButton);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBounds(201, 91, 622, 497);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JPanel jpanel_1 = new JPanel();
		jpanel_1.setBounds(10, 41, 176, 145);
		panel_2.add(jpanel_1);
		jpanel_1.setBackground(new Color(105, 105, 105));
		jpanel_1.setLayout(null);
		
		JPanel jpanel_1_header = new JPanel();
		jpanel_1_header.setBackground(new Color(128, 128, 128));
		jpanel_1_header.setBounds(0, 0, 176, 37);
		jpanel_1.add(jpanel_1_header);
		jpanel_1_header.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("BOOKS");
		lblNewLabel_2.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("SansSerif", Font.BOLD, 24));
		lblNewLabel_2.setBounds(10, 0, 121, 37);
		jpanel_1_header.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("00532");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_3.setBounds(0, 48, 169, 76);
		jpanel_1.add(lblNewLabel_3);
		
		JPanel jpanel_2 = new JPanel();
		jpanel_2.setBounds(214, 41, 185, 145);
		jpanel_2.setBackground(new Color(128, 128, 0));
		panel_2.add(jpanel_2);
		jpanel_2.setLayout(null);
		
		JPanel jpanel_2_header = new JPanel();
		jpanel_2_header.setBackground(new Color(128, 128, 64));
		jpanel_2_header.setBounds(0, 0, 185, 39);
		jpanel_2.add(jpanel_2_header);
		jpanel_2_header.setLayout(null);
		
		JLabel lblNewLabel_2_1 = new JLabel("MEMBERS");
		lblNewLabel_2_1.setBounds(10, 0, 132, 43);
		jpanel_2_header.add(lblNewLabel_2_1);
		lblNewLabel_2_1.setForeground(Color.WHITE);
		lblNewLabel_2_1.setFont(new Font("SansSerif", Font.BOLD, 24));
		
		JLabel lblNewLabel_3_1 = new JLabel("11389");
		lblNewLabel_3_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_3_1.setBounds(0, 50, 185, 76);
		jpanel_2.add(lblNewLabel_3_1);
		
		JPanel jpanel_3 = new JPanel();
		jpanel_3.setBounds(428, 41, 176, 145);
		jpanel_3.setBackground(new Color(100, 149, 237));
		panel_2.add(jpanel_3);
		jpanel_3.setLayout(null);
		
		JPanel jpanel_3_header = new JPanel();
		jpanel_3_header.setBackground(new Color(30, 144, 255));
		jpanel_3_header.setBounds(0, 0, 176, 41);
		jpanel_3.add(jpanel_3_header);
		jpanel_3_header.setLayout(null);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("REQUEST");
		lblNewLabel_2_1_1.setBounds(10, 0, 124, 41);
		jpanel_3_header.add(lblNewLabel_2_1_1);
		lblNewLabel_2_1_1.setForeground(Color.WHITE);
		lblNewLabel_2_1_1.setFont(new Font("SansSerif", Font.BOLD, 24));
		
		JLabel lblNewLabel_3_1_1 = new JLabel("18");
		lblNewLabel_3_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3_1_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_3_1_1.setBounds(0, 52, 169, 76);
		jpanel_3.add(lblNewLabel_3_1_1);
		
		JPanel jpanel_4_header = new JPanel();
		jpanel_4_header.setLayout(null);
		jpanel_4_header.setBackground(new Color(135, 206, 235));
		jpanel_4_header.setBounds(10, 286, 594, 145);
		panel_2.add(jpanel_4_header);
		
		JPanel jpanel_1_header_1 = new JPanel();
		jpanel_1_header_1.setLayout(null);
		jpanel_1_header_1.setBackground(new Color(176, 196, 222));
		jpanel_1_header_1.setBounds(0, 0, 594, 37);
		jpanel_4_header.add(jpanel_1_header_1);
		
		JLabel lblNewLabel_2_2 = new JLabel("BOOKS");
		lblNewLabel_2_2.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNewLabel_2_2.setForeground(Color.WHITE);
		lblNewLabel_2_2.setFont(new Font("SansSerif", Font.BOLD, 24));
		lblNewLabel_2_2.setBounds(10, 0, 121, 37);
		jpanel_1_header_1.add(lblNewLabel_2_2);
		
		JLabel lblNewLabel_3_2 = new JLabel("00532");
		lblNewLabel_3_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3_2.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_3_2.setBounds(0, 48, 169, 76);
		jpanel_4_header.add(lblNewLabel_3_2);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(143, 188, 143));
		panel_3.setBounds(2, 0, 821, 91);
		panel.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("LIBRARY MANAGEMENT SYSTEM");
		lblNewLabel.setVerticalAlignment(SwingConstants.TOP);
		lblNewLabel.setFont(new Font("Tw Cen MT", Font.PLAIN, 30));
		lblNewLabel.setBounds(263, 35, 425, 45);
		panel_3.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBounds(186, 11, 77, 73);
		panel_3.add(lblNewLabel_1);
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\Admin\\Downloads\\Itzikgur-My-Seven-Books-1.72.png"));
		
		

	}
	
	public void buttonHoverEffect()
	{
		Component [] comps = jpanel_Menu.getComponents();
		
		for(Component comp : comps)
		{
			
			
		}
				
			
	}
	
}

