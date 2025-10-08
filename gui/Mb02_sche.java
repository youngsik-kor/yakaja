package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import admin_Main.Admin_main;
import user_reservationDAO.ReservationDAO;

public class Mb02_sche extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private String id;
	private int reservation_id;
	private int ilsoo; // n박 m일에서 m의 값을 저장할 변수

	public Mb02_sche(String id) {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(224, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		this.id = id;

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbl_id = new JLabel("");
		lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_id.setBounds(12, 73, 91, 24);
		contentPane.add(lbl_id);
		lbl_id.setText(id);

		JLabel lbl_selected = new JLabel("___박___일");

		JLabel lbl_title = new JLabel("");
		lbl_title.setIcon(new ImageIcon(Mb02_sche.class.getResource("/img/yakaja_logo_300.png")));
		lbl_title.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_title.setBounds(-26, 10, 231, 118);
		contentPane.add(lbl_title);

		JLabel lbl_memb = new JLabel("회원님");
		lbl_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_memb.setBounds(120, 73, 66, 23);
		contentPane.add(lbl_memb);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(20, 120, 600, 700);
		contentPane.add(panel);
		panel.setLayout(null);

		JComboBox comboBox = new JComboBox();
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lbl_selected.setText((String) comboBox.getSelectedItem());
			}
		});
		comboBox.setBounds(138, 137, 309, 30);
		panel.add(comboBox);
		comboBox.setBackground(new Color(224, 255, 255));
		comboBox.setFont(new Font("나눔고딕", Font.PLAIN, 20));
		comboBox.setModel(new DefaultComboBoxModel(
				new String[] { "___박___일", "  1 박 2 일", "  2 박 3 일", "  3 박 4 일", "  4 박 5 일" }));

		JLabel lbl_scheSelect = new JLabel("일정 선택");
		lbl_scheSelect.setBounds(216, 64, 166, 35);
		panel.add(lbl_scheSelect);
		lbl_scheSelect.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
		lbl_scheSelect.setHorizontalAlignment(SwingConstants.CENTER);

		JButton btn_save = new JButton("저장");
		btn_save.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String soo = lbl_selected.getText();
				if (soo.equals("___박___일")) {
					JOptionPane.showMessageDialog(null, "일정을 선택해주세요.");
					return;
				}

				ilsoo = Integer.parseInt(soo.substring(6, 7));
				int days = ilsoo;

				ReservationDAO dao = null;
				try {
					dao = new ReservationDAO();
					reservation_id = dao.insertReservation(id, days);

					if (reservation_id > 0) {
						System.out.println("예약 저장 성공! reservation_id = " + reservation_id);
						dispose();
						new Mb03_map(id).setVisible(true);
						new Mb04_iljung(ilsoo, reservation_id);
					} else {
						JOptionPane.showMessageDialog(null, "예약 저장에 실패했습니다.");
					}
				} catch (Exception e1) {
					e1.printStackTrace();
					JOptionPane.showMessageDialog(null, "오류가 발생했습니다.");
				}
			}
		});
		btn_save.setForeground(new Color(255, 255, 255));
		btn_save.setBounds(226, 418, 146, 64);
		panel.add(btn_save);
		btn_save.setBackground(new Color(0, 128, 192));
		btn_save.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));

		lbl_selected.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
		lbl_selected.setBounds(149, 359, 190, 49);
		panel.add(lbl_selected);

		JLabel lbl_iljung = new JLabel("일정");
		lbl_iljung.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
		lbl_iljung.setBounds(364, 359, 160, 49);
		panel.add(lbl_iljung);

		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Mb02_sche.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 650, 870);
		contentPane.add(lbl_bgi);
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mb02_sche frame = new Mb02_sche("sampleId");
					frame.setVisible(true);
					frame.setResizable(false);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}
