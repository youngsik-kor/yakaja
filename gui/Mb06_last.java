package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import gui.Mb00_login;
import gui.Mb01_main;

public class Mb06_last extends JFrame {

	private JPanel contentPane;
	private JButton btn_ini;
	static String id ="";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mb06_last frame = new Mb06_last(id);
					frame.setVisible(true);
					frame.setResizable(false);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Mb06_last(String idL) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(176, 224, 230));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		id = idL;
		
		JButton btn_logout = new JButton("로그아웃");
		btn_logout.setForeground(new Color(255, 255, 255));
		btn_logout.setBackground(new Color(0, 128, 192));
		btn_logout.setBounds(483, 29, 128, 46);
		contentPane.add(btn_logout);
		btn_logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btn_logout.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				dispose();
				setVisible(false);
				new Mb00_login().setVisible(true);
				// 주석없애서 연결하기
				
			}
		});
		btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		
		JLabel lbl_logo = new JLabel("");
		lbl_logo.setIcon(new ImageIcon(Mb06_last.class.getResource("/img/yakaja_logo_300.png")));
		lbl_logo.setBounds(-26, 0, 231, 118);
		lbl_logo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		contentPane.add(lbl_logo);
		
		JLabel lbl_memb = new JLabel("회원님");
		lbl_memb.setBounds(120, 80, 66, 23);
		lbl_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		contentPane.add(lbl_memb);
		
		JLabel lbl_id = new JLabel("");
		lbl_id.setBounds(29, 73, 79, 41);
		lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		contentPane.add(lbl_id);
		lbl_id.setText(id);
		
		JPanel panel = new JPanel();
		panel.setBounds(12, 118, 600, 700);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lbl_happy = new JLabel("즐거운 여행 되세요~ :)");
		lbl_happy.setBounds(129, 123, 495, 149);
		lbl_happy.setForeground(new Color(255, 255, 255));
		lbl_happy.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		panel.add(lbl_happy);
		
		btn_ini = new JButton("처음으로");
		btn_ini.setBackground(new Color(0, 128, 192));
		btn_ini.setForeground(new Color(255, 255, 255));
		btn_ini.setBounds(230, 574, 128, 46);
		btn_ini.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_ini.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				dispose();
				setVisible(false);
				new Mb01_main(id).setVisible(true);
				//  ㄴ 주석 없애서 연결하기
				//ppt2번으로 이동
				//new pp2번();
				dispose();
			}
		});
		btn_ini.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		panel.add(btn_ini);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Mb06_last.class.getResource("/img/여행일러스트.png")));
		lblNewLabel.setBounds(0, 0, 600, 700);
		panel.add(lblNewLabel);
		
		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Mb06_last.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 670, 870);
		contentPane.add(lbl_bgi);
	}

	public Mb06_last() {
		
	}
}
