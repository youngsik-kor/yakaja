package admin_Reserve;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import admin_DAO.Admin_DAO;
import admin_Main.Admin_main;
import user_reservationDAO.ReservationDAO;
import user_reservationVO.ReservationVO;
import javax.swing.ImageIcon;

public class Admin_reserve extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JPanel panel;
	private JTextArea textArea;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Admin_reserve frame = new Admin_reserve();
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
	public Admin_reserve() {

		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 1000);
		setLocationRelativeTo(null);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(224, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbl_logo = new JLabel("");
		lbl_logo.setIcon(new ImageIcon(Admin_reserve.class.getResource("/img/yakaja_logo_300.png")));
		lbl_logo.setBounds(-26, 0, 231, 118);
		lbl_logo.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_logo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		contentPane.add(lbl_logo);

		JLabel lbl_admin = new JLabel("관리자모드");
		lbl_admin.setBounds(22, 68, 146, 32);
		lbl_admin.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_admin.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		contentPane.add(lbl_admin);

		JPanel panel = new JPanel();
		panel.setBounds(20, 110, 1250, 800);
		panel.setBackground(new Color(255, 255, 255));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JButton btn_delete = new JButton("삭제");
		btn_delete.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_delete.setBounds(1081, 40, 128, 46);		
		btn_delete.setForeground(new Color(255, 255, 255));
		btn_delete.setBackground(new Color(0, 128, 192));
		
		
				// "삭제" 버튼에 ActionListener 추가
				btn_delete.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						String input = JOptionPane.showInputDialog("삭제할 예약 번호를 입력하세요:");
		
				        if (input != null && !input.trim().isEmpty()) {
				            try {
				                int reservationId = Integer.parseInt(input.trim());
				                ReservationDAO dao = new ReservationDAO();
				                int result = dao.delRes(reservationId); // 👈 여기가 포인트
		
				                if (result > 0) {
				                    JOptionPane.showMessageDialog(null, "예약 삭제 성공!");
				                } else {
				                    JOptionPane.showMessageDialog(null, "해당 예약 번호가 존재하지 않습니다.");
				                }
				            } catch (NumberFormatException ex) {
				                JOptionPane.showMessageDialog(null, "숫자 형식의 예약 번호를 입력하세요.");
				            } catch (Exception ex) {
				                ex.printStackTrace();
				                JOptionPane.showMessageDialog(null, "삭제 중 오류 발생: " + ex.getMessage());
				            }
				        } else {
				            JOptionPane.showMessageDialog(null, "예약 번호를 입력해주세요.");
				        }
		
					}
				});
				
						
						panel.add(btn_delete);

		JLabel lbl_reserv = new JLabel("예약 현황");
		lbl_reserv.setBounds(20, 20, 200, 50);
		lbl_reserv.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		panel.add(lbl_reserv);

		textArea = new JTextArea();
		textArea.setBackground(new Color(223, 235, 244));
		textArea.setEditable(false); // 수정 불가능하게
		textArea.setFont(new Font("나눔고딕", Font.PLAIN, 20));
		textArea.setLineWrap(true); // 줄바꿈 설정

		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setBounds(25, 100, 1200, 600);
		panel.add(scrollPane);
		
		JButton btn_jo = new JButton("보기");
		btn_jo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_jo.setBounds(918, 40, 128, 46);
		btn_jo.setForeground(new Color(255, 255, 255));
		btn_jo.setBackground(new Color(0, 128, 192));
		btn_jo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				btn_jo.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							Admin_DAO dao = new Admin_DAO();
							ArrayList<ReservationVO> list = dao.getRes();

							StringBuilder sb = new StringBuilder();
							sb.append("예약번호\t\t회원ID\t\t일수\t\t총금액\n");
							sb.append("=======================================================================================\n");

							for (ReservationVO vo : list) {
								sb.append(vo.getReservation_id()).append("\t\t")
								  .append(vo.getMember_id()).append("\t\t")
								  .append(vo.getDays()).append("\t\t")
								  .append(vo.getTotal_price()).append("\n");
							}

							textArea.setText(sb.toString());

						} catch (Exception ex) {
							ex.printStackTrace();
							JOptionPane.showMessageDialog(null, "예약 목록을 불러오는 중 오류 발생: " + ex.getMessage());
						}
					}
				});

				
			}
		});
		panel.add(btn_jo);

	

		JButton btn_pre = new JButton("뒤로가기");
		btn_pre.setForeground(new Color(255, 255, 255));
		btn_pre.setBounds(30, 724, 128, 46);
		panel.add(btn_pre);
		btn_pre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// 관리자 초기 화면으로
				dispose();
				setVisible(false);
				Admin_main main01 = new Admin_main();
				main01.setVisible(true);

			}
		});
		btn_pre.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				// 관리자 메인화면으로
			}
		});
		btn_pre.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_pre.setBackground(new Color(0, 128, 192));
		
		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Admin_reserve.class.getResource("/img/구름배경B.png")));
		lbl_bgi.setBounds(0, 0, 1300, 1000);
		contentPane.add(lbl_bgi);

	}

}
