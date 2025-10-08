package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import user_reservationDAO.ReservationDAO;
import user_reservation_detailDAO.Reservation_detailDAO;

public class Mb02_01_bul extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public String textToDisplay = "";
	static String id = "";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					String testId = "qwerty";
					Mb02_01_bul frame = new Mb02_01_bul(testId);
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
	public Mb02_01_bul(String userid) {
		id = userid;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(176, 224, 230));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBounds(12, 110, 600, 700);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 107, 576, 504);
		panel.setBackground(new Color(255, 255, 255));
		panel.add(scrollPane);

		JTextArea textArea_one = new JTextArea();
		scrollPane.setViewportView(textArea_one);
		textArea_one.setBackground(new Color(223, 235, 244));
		textArea_one.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 15));
		loadResDe(id, textArea_one);

		JButton btn_delete = new JButton("삭제하기");
		btn_delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_delete.setForeground(Color.WHITE);
		btn_delete.setBackground(new Color(0, 128, 192));
		btn_delete.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				try {
		            // 몇일차를 삭제할지 입력 받기
		            String inputDay = JOptionPane.showInputDialog(null, "삭제할 Day를 입력하세요 (숫자만):", "Day 선택", JOptionPane.QUESTION_MESSAGE);

		            if (inputDay != null && !inputDay.trim().isEmpty()) {
		                int day = Integer.parseInt(inputDay.trim());

		                int confirm = JOptionPane.showConfirmDialog(null, day + "일차를 삭제하시겠습니까?", "삭제 확인", JOptionPane.YES_NO_OPTION);
		                if (confirm == JOptionPane.YES_OPTION) {
		                    Reservation_detailDAO rddao = new Reservation_detailDAO();
		                    int deleteCount = rddao.delResDeByMemIdAndDay(id, day);

		                    if (deleteCount > 0) {
		                        JOptionPane.showMessageDialog(null, day + "일차 삭제가 완료되었습니다!");
		                        // 삭제 후 텍스트 다시 불러오기
		                        loadResDe(id, textArea_one);
		                    } else {
		                        JOptionPane.showMessageDialog(null, day + "일차에 삭제할 데이터가 없습니다.");
		                    }
		                } else {
		                    JOptionPane.showMessageDialog(null, "삭제가 취소되었습니다.");
		                }
		            } else {
		                JOptionPane.showMessageDialog(null, "Day를 올바르게 입력하세요.");
		            }
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "숫자만 입력해주세요.");
		        } catch (Exception ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(null, "삭제 중 오류가 발생했습니다.");
		        }
			}
		});
		btn_delete.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_delete.setBounds(89, 634, 117, 49);
		panel.add(btn_delete);

		JButton btn_pay = new JButton("결제하기");
		btn_pay.setForeground(Color.WHITE);
		btn_pay.setBackground(new Color(0, 128, 192));
		btn_pay.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_pay.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ReservationDAO rsdao;
				try {
					rsdao = new ReservationDAO();
					int  reservation_id = rsdao.getResID(userid);
					setVisible(false);
					new Mb05_pay(userid, reservation_id).setVisible(true);
				} catch (ClassNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
			}
		});
		btn_pay.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_pay.setBounds(387, 634, 117, 49);
		panel.add(btn_pay);

		JButton btn_reset = new JButton("처음으로");
		btn_reset.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				// 메인 화면으로 이동
				// dispose();
				setVisible(false);
				new Mb01_main(id).setVisible(true);
			}
		});
		btn_reset.setForeground(Color.WHITE);
		btn_reset.setBackground(new Color(0, 128, 192));
		btn_reset.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_reset.setBounds(463, 45, 125, 43);
		panel.add(btn_reset);

		JLabel lbl_plan = new JLabel("여행일정");
		lbl_plan.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_plan.setBounds(12, 10, 174, 70);
		panel.add(lbl_plan);

		JButton btn_logout = new JButton("로그아웃");
		btn_logout.setForeground(Color.WHITE);
		btn_logout.setBackground(new Color(0, 128, 192));
		btn_logout.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				// 로그인 창으로 넘어가게 하기
				// dispose();
				setVisible(false);
				new Mb00_login().setVisible(true);
			}
		});
		btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_logout.setBounds(478, 32, 127, 47);
		contentPane.add(btn_logout);

		JLabel lbl_mb = new JLabel("회원님");
		lbl_mb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_mb.setBounds(111, 69, 69, 31);
		contentPane.add(lbl_mb);

		JLabel lbl_id = new JLabel("<dynamic>");
		lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_id.setBounds(12, 69, 87, 31);
		contentPane.add(lbl_id);
		lbl_id.setText(id);

		JLabel lbl_logo = new JLabel("New label");
		lbl_logo.setIcon(new ImageIcon(Mb02_01_bul.class.getResource("/img/yakaja_logo_300.png")));
		lbl_logo.setBounds(-51, 10, 231, 118);
		contentPane.add(lbl_logo);

		JLabel lbl_bgi = new JLabel("New label");
		lbl_bgi.setIcon(new ImageIcon(Mb02_01_bul.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 670, 870);
		contentPane.add(lbl_bgi);
	}

	public void loadResDe(String memberId, JTextArea textArea) {
		try {
			Reservation_detailDAO rddao = new Reservation_detailDAO();
			ArrayList<String> details = rddao.getResDeByMemId(memberId);

			if (details.isEmpty()) {
				textArea.setText("예약 정보가 없습니다.");
			} else {
				StringBuilder sb = new StringBuilder();
				for (String line : details) {
					sb.append(line).append("\n");
				}
				textArea.setText(sb.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
			textArea.setText("데이터 로드 중 오류가 발생했습니다.");
		}
	}

}
