package admin_User;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import admin_DAO.Admin_DAO;
import admin_Main.Admin_main;
import user_memberVO.MemberVO;
import javax.swing.ImageIcon;

public class Admin_User extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Admin_DAO tidao;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Admin_User frame = new Admin_User();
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
	 * @throws SQLException 
	 * @throws ClassNotFoundException 
	 */
	public Admin_User() throws ClassNotFoundException, SQLException {
		tidao = new Admin_DAO();
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 1000);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(224, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbl_logo = new JLabel("");
		lbl_logo.setIcon(new ImageIcon(Admin_User.class.getResource("/img/yakaja_logo_300.png")));
		lbl_logo.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_logo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_logo.setBounds(-26, 0, 231, 118);
		contentPane.add(lbl_logo);

		JLabel lbl_admin = new JLabel("관리자모드");
		lbl_admin.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_admin.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_admin.setBounds(22, 68, 146, 32);
		contentPane.add(lbl_admin);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(20, 110, 1250, 800);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lbl_memb = new JLabel("회원정보");
		lbl_memb.setBounds(20, 20, 200, 50);
		lbl_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		panel.add(lbl_memb);

		JButton btn_delete = new JButton("삭제");
		btn_delete.setBounds(1081, 40, 128, 46);
		btn_delete.setForeground(new Color(255, 255, 255));
		btn_delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
		        String memberId = JOptionPane.showInputDialog("삭제할 회원의 ID를 입력하세요:");

		        if (memberId != null && !memberId.trim().isEmpty()) {
		            try {
		                Admin_DAO dao = new Admin_DAO();
		                boolean isDeleted = dao.delMem(memberId.trim());

		                if (isDeleted) {
		                    JOptionPane.showMessageDialog(null, "회원 삭제 완료!");
		                    textArea.setText(""); // 필요 시 텍스트 영역 초기화 또는 새로고침
		                } else {
		                    JOptionPane.showMessageDialog(null, "회원 삭제 실패! 존재하지 않는 ID일 수 있습니다.");
		                }

		            } catch (Exception ex) {
		                ex.printStackTrace();
		                JOptionPane.showMessageDialog(null, "삭제 중 오류 발생: " + ex.getMessage());
		            }
		        } else {
		            JOptionPane.showMessageDialog(null, "ID를 입력해주세요.");
		        }
			}
		});
		btn_delete.setBackground(new Color(0, 128, 192));
		btn_delete.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		panel.add(btn_delete);

		JButton btn_jo = new JButton("보기");
		btn_jo.setBounds(918, 40, 128, 46);
		btn_jo.setForeground(new Color(255, 255, 255));
		btn_jo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		btn_jo.setBackground(new Color(0, 128, 192));
		btn_jo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_jo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				btn_jo.addActionListener(new ActionListener() {
				    public void actionPerformed(ActionEvent e) {
				        try {
				            Admin_DAO tidao = new Admin_DAO();  // DAO 객체 생성
				            ArrayList<MemberVO> userList = tidao.getMem();

				            StringBuilder sb = new StringBuilder();

				            for (MemberVO vo : userList) {
				                sb.append("ID: ").append(vo.getId())
				                  .append("\tPW: ").append(vo.getpw())
				                  .append("\n");
				            }

				            // 결과 출력 또는 안내 메시지
				            if (sb.length() == 0) {
				                textArea.setText("회원 정보가 없습니다.");
				            } else {
				                textArea.setText(sb.toString());
				            }

				        } catch (SQLException ex) {
				            ex.printStackTrace();
				            JOptionPane.showMessageDialog(null, "회원 정보를 불러오는 중 오류 발생: " + ex.getMessage());
				        }
				    }
				});


}
		});
		panel.add(btn_jo);

		textArea = new JTextArea();
		textArea.setFont(new Font("나눔고딕", Font.PLAIN, 24));
		textArea.setBounds(25, 100, 1200, 600);
		textArea.setBackground(new Color(223, 235, 244));
		panel.add(textArea);

		JButton btn_pre = new JButton("뒤로가기");
		btn_pre.setForeground(new Color(255, 255, 255));
		btn_pre.setBounds(30, 724, 128, 46);
		panel.add(btn_pre);
		btn_pre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_pre.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				//관리자 메인화면으로
				dispose();
				setVisible(false);
				Admin_main main01 = new Admin_main();
				main01.setVisible(true);
			}
		});
		btn_pre.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_pre.setBackground(new Color(0, 128, 192));
		
		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Admin_User.class.getResource("/img/구름배경B.png")));
		lbl_bgi.setBounds(0, 0, 1300, 1000);
		contentPane.add(lbl_bgi);
	}
}
