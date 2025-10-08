package admin_Main;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import admin_ItemInfo.Admin_ItemInfo;
import admin_Reserve.Admin_reserve;
import admin_User.Admin_User;
import gui.Mb00_login;
import javax.swing.ImageIcon;

public class Admin_main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Admin_main frame = new Admin_main();
					frame.setResizable(false);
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
	public Admin_main() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(224, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbl_logo = new JLabel("");
		lbl_logo.setBounds(-26, 0, 231, 118);
		lbl_logo.setIcon(new ImageIcon(Admin_main.class.getResource("/img/yakaja_logo_300.png")));
		lbl_logo.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_logo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		contentPane.add(lbl_logo);

		JLabel lbl_admin = new JLabel("관리자모드");
		lbl_admin.setBounds(22, 68, 146, 32);
		lbl_admin.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_admin.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		contentPane.add(lbl_admin);

		JPanel panel = new JPanel();
		panel.setBounds(20, 120, 600, 700);
		panel.setBackground(new Color(255, 255, 255));
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lbl_main = new JLabel("관리자 메인화면");
		lbl_main.setBounds(150, 20, 300, 50);
		lbl_main.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		panel.add(lbl_main);

		JButton btn_trip = new JButton("여행정보");
		btn_trip.setForeground(new Color(255, 255, 255));
		btn_trip.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				setVisible(false);
				Admin_ItemInfo admin_ItemInfo = new Admin_ItemInfo();
				admin_ItemInfo.setVisible(true);
			}
		});
		btn_trip.setBackground(new Color(0, 128, 192));
		btn_trip.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
		btn_trip.setBounds(180, 297, 240, 90);
		panel.add(btn_trip);

		JButton btn_memb = new JButton("회원정보");
		btn_memb.setForeground(new Color(255, 255, 255));
		btn_memb.setBackground(new Color(0, 128, 192));
		btn_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
		btn_memb.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				dispose();
				setVisible(false);
				Admin_User user01 = null;
				try {
					user01 = new Admin_User();
				} catch (ClassNotFoundException e1) {

					e1.printStackTrace();
				} catch (SQLException e1) {

					e1.printStackTrace();
				}
				user01.setVisible(true);

			}
		});

		btn_memb.setBounds(180, 134, 240, 90);
		panel.add(btn_memb);

		JButton btn_reserv = new JButton("예약 현황");
		btn_reserv.setForeground(new Color(255, 255, 255));
		btn_reserv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				dispose();
				setVisible(false);
				Admin_reserve reserve01 = new Admin_reserve();
				reserve01.setVisible(true);

			}
		});
		btn_reserv.setBounds(180, 477, 240, 90);
		panel.add(btn_reserv);
		btn_reserv.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
		btn_reserv.setBackground(new Color(0, 128, 192));

		JButton btn_logout = new JButton("로그아웃");
		btn_logout.setForeground(new Color(255, 255, 255));
		btn_logout.setBounds(483, 29, 128, 46);
		btn_logout.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				// 로그아웃-> 로그인 화면으로
				dispose();
				setVisible(false);
				 Mb00_login login = new Mb00_login();
				login.setVisible(true);
			}
		});
		btn_logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_logout.setBackground(new Color(0, 128, 192));
		contentPane.add(btn_logout);
		
		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Admin_main.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 650, 870);
		contentPane.add(lbl_bgi);
	}
}
