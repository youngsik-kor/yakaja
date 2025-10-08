package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import admin_Main.Admin_main;
import gui.Mb01_main;
import user_memberDAO.MemberDAO;
import gui.Mb01_01_Gaip;

public class Mb00_login extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txt_IDinput;
	private JTextField txt_PWinput;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mb00_login frame = new Mb00_login();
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
	public Mb00_login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbl_logol = new JLabel("");
		lbl_logol.setBounds(12, 31, 624, 391);
		contentPane.add(lbl_logol);
		lbl_logol.setIcon(new ImageIcon(Mb00_login.class.getResource("/img/yakaja_logo_600.png")));

		JLabel lbl_ID = new JLabel("ID:");
		lbl_ID.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_ID.setBounds(65, 488, 94, 41);
		contentPane.add(lbl_ID);

		JLabel lbl_PW = new JLabel("PW:");
		lbl_PW.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_PW.setBounds(65, 574, 94, 41);
		contentPane.add(lbl_PW);

		txt_IDinput = new JTextField();
		txt_IDinput.setFont(new Font("나눔고딕", Font.PLAIN, 15));
		txt_IDinput.setBounds(165, 488, 258, 41);
		contentPane.add(txt_IDinput);
		txt_IDinput.setColumns(10);

		txt_PWinput = new JPasswordField();
		txt_PWinput.setFont(new Font("나눔고딕", Font.PLAIN, 15));
		txt_PWinput.setColumns(10);
		txt_PWinput.setBounds(165, 574, 258, 41);
		contentPane.add(txt_PWinput);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(24, 411, 600, 300);
		contentPane.add(panel);
		panel.setLayout(null);

		/////////// 회원가입 버튼/////////////////

		JButton btn_memb = new JButton("회원가입");
		btn_memb.setBounds(409, 154, 165, 63);
		panel.add(btn_memb);
		btn_memb.setForeground(new Color(255, 255, 255));
		btn_memb.setBackground(new Color(0, 128, 192));
		btn_memb.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setVisible(false);// 현재창 종료
				new Mb01_01_Gaip().setVisible(true);// 회원가입창으로 이동
			}
		});
		btn_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));

		///////////// 로그인 버튼//////////////////

		JButton btn_Mb00_longin = new JButton("로그인");
		btn_Mb00_longin.setBounds(409, 65, 165, 63);
		panel.add(btn_Mb00_longin);
		btn_Mb00_longin.setBackground(new Color(0, 128, 192));
		btn_Mb00_longin.setForeground(new Color(255, 255, 255));
		btn_Mb00_longin.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				String id = txt_IDinput.getText().trim();
				String pw = txt_PWinput.getText().trim();

				// 👉 입력값이 비어있는지 확인
				if (id.isEmpty() || pw.isEmpty()) {
					JOptionPane.showMessageDialog(btn_Mb00_longin, "아이디와 비밀번호를 모두 입력해주세요.", "입력 오류",
							JOptionPane.WARNING_MESSAGE);
					return; // 중단
				}

				// 👉 이 아래에 실제 로그인 검증 로직이 들어가야 합니다
				try {
					MemberDAO dao = new MemberDAO();
					String role = dao.loginCheck(id, pw); // 로그인 메서드는 예시입니다

					if (role == null) {
						JOptionPane.showMessageDialog(btn_Mb00_longin, "아이디 또는 비밀번호가 올바르지 않습니다.", "로그인 실패",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					setVisible(false);

					if (role.equals("admin")) {
						// 관리자 화면 열기 (예시)
						new Admin_main().setVisible(true);
					} else {
						new Mb01_main(id).setVisible(true);
					}

				} catch (Exception ex) {
					ex.printStackTrace();
					JOptionPane.showMessageDialog(btn_Mb00_longin, "로그인 중 오류가 발생했습니다.", "DB 오류",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		btn_Mb00_longin.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));

		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Mb00_login.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 10, 800, 890);
		contentPane.add(lbl_bgi);
		lbl_bgi.setVisible(true);
	}
}
