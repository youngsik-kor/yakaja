package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import user_itemDAO.ItemDAO;

public class Mb03_map extends JFrame {

	private JPanel contentPane;
	int location;
	String[] city1 = { "서울", "가평" };// 경기
	String[] city2 = { "제천", "부여" };// 충청
	String[] city3 = { "광주", "전주" };// 전라
	String[] city4 = { "춘천", "속초" };// 강원
	String[] city5 = { "경주", "구미" };// 경상
	String[] city6 = { "북쪽", "남쪽" };// 제주

	// --------list model 저장할 array----//
	String [] mat = {};
	String [] suk = {};
	String [] myung = {};
	
	int cityv = 6666;// 팝업창에서 선택한 city[]값에 대한 리턴값 = 0 or 1(city[]의 index)

	// ------------id 가져오는 생성자-----------------//
	public Mb03_map(String getid) throws ClassNotFoundException, SQLException {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		String id = getid;// 생성자로 받아온 id 저장
		
		
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lbl_title = new JLabel("");
		lbl_title.setIcon(new ImageIcon(Mb03_map.class.getResource("/img/yakaja_logo_300.png")));
		lbl_title.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_title.setBounds(0, 0, 231, 118);
		contentPane.add(lbl_title);

		JLabel lbl_id = new JLabel("");
		lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_id.setBounds(22, 88, 91, 24);
		contentPane.add(lbl_id);

		lbl_id.setText(id);// 생성자로 받아온 id 출력

		JLabel lbl_memb = new JLabel("회원님");
		lbl_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_memb.setBounds(142, 88, 91, 20);
		contentPane.add(lbl_memb);

		// -------------------로그아웃 버튼------------------------//
		JButton btn_logout = new JButton("로그아웃");
		btn_logout.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				dispose();
				setVisible(false);
				new Mb00_login().setVisible(true);// login 창으로 이동
			}
		});
		btn_logout.setForeground(Color.WHITE);
		btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_logout.setBackground(new Color(0, 128, 192));
		btn_logout.setBounds(460, 28, 128, 46);
		contentPane.add(btn_logout);

		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(20, 120, 600, 700);
		contentPane.add(panel);
		panel.setLayout(null);

		
		
		
		
		// -------------경기도 지도 버튼------------------//
		JButton btn_gyeonggi = new JButton("경기도");
		btn_gyeonggi.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 1;// 경기도: city1[]배열={서울,가평}
				cityv = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city1, city1[0]);

				if (cityv == JOptionPane.CLOSED_OPTION)// X버튼 눌렀을 때: 그대로 map창
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				else if (cityv == 0 || cityv == 1) {// 지역 선택했을 때
					ItemDAO itemdao = null;
					
						itemdao = new ItemDAO();
					
					if(itemdao != null) {
					mat = itemdao.getItem_str("맛집",location);
					//for (int i = 0; i < mat.length; i++) {
					//	System.out.println(mat[i]);
					//}
					suk = itemdao.getItem_str("숙박", location);
					//for (int i = 0; i < suk.length; i++)
					//System.out.println(suk[i]);
					myung = itemdao.getItem_str("관광",location);
					dispose();
					setVisible(false);
					}
					try {
						new Mb04_iljung(id, location, city1[cityv],mat,suk,myung).setVisible(true);
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}// 지역 값 가지고 다음창으로 이동
				}
			}
		});
		btn_gyeonggi.setOpaque(false); // 지도 버튼 배경을 투명하게 설정
		btn_gyeonggi.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_gyeonggi.setBorderPainted(false);
		btn_gyeonggi.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_gyeonggi.setBounds(195, 185, 103, 71);
		panel.add(btn_gyeonggi);

		// ----------------강원도 지도 버튼-------------------//
		JButton btn_gangwon = new JButton("강원도");
		btn_gangwon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 2;// 강원도: city4[]={춘천,속초}
				cityv = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city4, city4[0]);
				if (cityv == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				else if (cityv == 0 || cityv == 1) {
					ItemDAO itemdao=null;

						itemdao = new ItemDAO();
					
					if(itemdao!=null) {
					mat = itemdao.getItem_str("맛집",location);
					suk = itemdao.getItem_str("숙박", location);
					myung = itemdao.getItem_str("관광",location);
					dispose();
					setVisible(false);
					}
					try {
						new Mb04_iljung(id, location, city4[cityv],mat,suk,myung).setVisible(true);
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}

		});
		btn_gangwon.setOpaque(false); // 배경을 투명하게 설정
		btn_gangwon.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_gangwon.setBorderPainted(false);
		btn_gangwon.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_gangwon.setBounds(301, 138, 121, 118);
		panel.add(btn_gangwon);

		// -------------충청도 지도 버튼----------------------//
		JButton btn_chungcheong = new JButton("충청도");
		btn_chungcheong.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 3;// 충청도: city2[]={제천, 부여}
				cityv = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city2, city2[0]);
				if (cityv == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				else if (cityv == 0 || cityv == 1) {
					ItemDAO itemdao=null;

						itemdao = new ItemDAO();
					
					if(itemdao!=null) {
					mat = itemdao.getItem_str("맛집",location);
					suk = itemdao.getItem_str("숙박", location);
					myung = itemdao.getItem_str("관광",location);
					dispose();
					setVisible(false);
					}
					try {
						new Mb04_iljung(id, location, city2[cityv],mat,suk,myung).setVisible(true);
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					
				}
				
			}
		});
		btn_chungcheong.setOpaque(false); // 배경을 투명하게 설정
		btn_chungcheong.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_chungcheong.setBorderPainted(false);
		btn_chungcheong.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_chungcheong.setBounds(167, 280, 140, 97);
		panel.add(btn_chungcheong);

		// -----------전라도 지도 버튼-----------//
		JButton btn_jeonla = new JButton("전라도");
		btn_jeonla.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 4;// 전라도: city3[] = {광주,전주}
				cityv = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택", JOptionPane.YES_NO_CANCEL_OPTION,
						JOptionPane.QUESTION_MESSAGE, null, city3, city3[0]);
				System.out.println(cityv);
				if (cityv == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				else if (cityv == 0 || cityv == 1) {
					ItemDAO itemdao=null;

						itemdao = new ItemDAO();
						
					if(itemdao!=null) {
					mat = itemdao.getItem_str("맛집",location);
					suk = itemdao.getItem_str("숙박", location);
					myung = itemdao.getItem_str("관광",location);
					dispose();
					setVisible(false);
					}
					try {
						new Mb04_iljung(id, location, city3[cityv],mat,suk,myung).setVisible(true);
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		});
		btn_jeonla.setOpaque(false); // 배경을 투명하게 설정
		btn_jeonla.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_jeonla.setBorderPainted(false);
		btn_jeonla.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_jeonla.setBounds(140, 398, 127, 152);
		panel.add(btn_jeonla);

		// --------------경상도 지도 버튼----------//
		JButton btn_gyeongsang = new JButton("경상도");
		btn_gyeongsang.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 5;// 경상도: city5[]={경주,구미}
				cityv = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city5, city5[0]);
				System.out.println(cityv);
				if (cityv == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				else if (cityv == 0 || cityv == 1) {
					ItemDAO itemdao=null;
						itemdao = new ItemDAO();
				
					if(itemdao!=null) {
					mat = itemdao.getItem_str("맛집",location);
					suk = itemdao.getItem_str("숙박", location);
					myung = itemdao.getItem_str("관광",location);
					dispose();
					setVisible(false);
					}
					try {
						new Mb04_iljung(id, location, city5[cityv],mat,suk,myung).setVisible(true);
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
			}
		});
		btn_gyeongsang.setOpaque(false); // 배경을 투명하게 설정
		btn_gyeongsang.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_gyeongsang.setBorderPainted(false);
		btn_gyeongsang.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_gyeongsang.setBounds(303, 312, 140, 198);
		panel.add(btn_gyeongsang);

		// ------------제주도 지도 버튼---------------------//
		JButton btn_jeju = new JButton("제주도");
		btn_jeju.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 6;// 제주도: city6[]={북쪽,남쪽}
				cityv = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택", JOptionPane.YES_NO_CANCEL_OPTION,
						JOptionPane.QUESTION_MESSAGE, null, city6, city6[0]);
				if (cityv == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				else if (cityv == 0 || cityv == 1) {
					ItemDAO itemdao=null;
					itemdao = new ItemDAO();
				
						
					if(itemdao!=null) {
					mat = itemdao.getItem_str("맛집",location);
					suk = itemdao.getItem_str("숙박", location);
					myung = itemdao.getItem_str("관광",location);
					dispose();
					setVisible(false);
					}
					try {
						new Mb04_iljung(id, location, city6[cityv],mat,suk,myung).setVisible(true);
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
				}
				// item table에서 regionid(6)에 제주도에 해당하는 것 조회& array에 저장

			}
		});
		btn_jeju.setOpaque(false); // 배경을 투명하게 설정
		btn_jeju.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_jeju.setBorderPainted(false);
		btn_jeju.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 17));
		btn_jeju.setBounds(211, 597, 140, 71);
		panel.add(btn_jeju);

		JLabel lbl_map = new JLabel("New label");
		lbl_map.setIcon(new ImageIcon(Mb03_map.class.getResource("/img/지도.png")));
		lbl_map.setBounds(62, 70, 483, 601);
		panel.add(lbl_map);

		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Mb03_map.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 650, 870);
		contentPane.add(lbl_bgi);

	}

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mb03_map frame = new Mb03_map();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

	}

	public Mb03_map() {// 디폴트생성자: GUI 화면 구성할때 사용한 것-> 최종본에는 삭제 필요
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btn_logout = new JButton("로그아웃");
		btn_logout.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				dispose();
				setVisible(false);
				new Mb00_login().setVisible(true);
			}
		});
		btn_logout.setForeground(new Color(255, 255, 255));
		btn_logout.setBackground(new Color(0, 128, 192));
		btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_logout.setBounds(483, 29, 128, 46);
		contentPane.add(btn_logout);

		JLabel lbl_title = new JLabel("");
		lbl_title.setIcon(new ImageIcon(Mb03_map.class.getResource("/img/yakaja_logo_300.png")));
		lbl_title.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_title.setBounds(0, 0, 231, 118);
		contentPane.add(lbl_title);

		JLabel lbl_id = new JLabel("");
		lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_id.setBounds(22, 88, 91, 24);
		contentPane.add(lbl_id);
		// lbl_id.setText();

		JLabel lbl_memb = new JLabel("회원님");
		lbl_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_memb.setBounds(142, 88, 91, 20);
		contentPane.add(lbl_memb);

		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(20, 120, 600, 700);
		contentPane.add(panel);
		panel.setLayout(null);

		JButton btn_gyeonggi = new JButton("경기도");
		btn_gyeonggi.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 1;
				String[] city = { "서울", "가평" };
				int value = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city, city[0]);
				System.out.println(value);
				if (value == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				// 다음페이지 넘어가기
			}
		});
		btn_gyeonggi.setOpaque(false); // 배경을 투명하게 설정
		btn_gyeonggi.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_gyeonggi.setBorderPainted(false);
		btn_gyeonggi.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_gyeonggi.setBounds(195, 185, 103, 71);
		setLocationRelativeTo(null);
		panel.add(btn_gyeonggi);

		JButton btn_chungcheong = new JButton("충청도");
		btn_chungcheong.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 2;
				String[] city = { "제천", "부여" };
				int value = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city, city[0]);
				System.out.println(value);
				if (value == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				// 다음페이지 넘어가기
			}
		});
		btn_chungcheong.setOpaque(false); // 배경을 투명하게 설정
		btn_chungcheong.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_chungcheong.setBorderPainted(false);
		btn_chungcheong.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_chungcheong.setBounds(167, 280, 140, 97);
		setLocationRelativeTo(null);
		panel.add(btn_chungcheong);

		JButton btn_jeonla = new JButton("전라도");
		btn_jeonla.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 3;
				String[] city = { "광주", "전주" };
				int value = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city, city[0]);
				System.out.println(value);
				if (value == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				// 다음페이지 넘어가기
			}
		});
		btn_jeonla.setOpaque(false); // 배경을 투명하게 설정
		btn_jeonla.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_jeonla.setBorderPainted(false);
		btn_jeonla.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_jeonla.setBounds(140, 398, 127, 152);
		setLocationRelativeTo(null);
		panel.add(btn_jeonla);

		JButton btn_jeju = new JButton("제주도");
		btn_jeju.setForeground(new Color(0, 0, 0));
		btn_jeju.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				location = 6;
				String[] city = { "북쪽", "남쪽" };
				int value = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city, city[0]);
				System.out.println(value);
				if (value == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				// 다음페이지 넘어가기

			}
		});

		btn_jeju.setOpaque(false); // 배경을 투명하게 설정
		btn_jeju.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_jeju.setBorderPainted(false);
		btn_jeju.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 17));
		btn_jeju.setBounds(211, 597, 140, 71);
		setLocationRelativeTo(null);
		panel.add(btn_jeju);

		JButton btn_gyeongsang = new JButton("경상도");
		btn_gyeongsang.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 5;
				String[] city = { "경주", "구미" };
				int value = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city, city[0]);
				System.out.println(value);
				if (value == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				// 다음페이지 넘어가기
			}
		});
		btn_gyeongsang.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btn_gyeongsang.setOpaque(false); // 배경을 투명하게 설정
		btn_gyeongsang.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_gyeongsang.setBorderPainted(false);
		btn_gyeongsang.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_gyeongsang.setBounds(303, 312, 140, 198);
		panel.add(btn_gyeongsang);

		JButton btn_gangwon = new JButton("강원도");
		btn_gangwon.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				location = 4;
				String[] city = { "춘천", "속초" };
				int value = JOptionPane.showOptionDialog(null, "지역을 선택하세요.", "지역선택",
						JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, city, city[0]);
				System.out.println(value);
				if (value == JOptionPane.CLOSED_OPTION)
					JOptionPane.showMessageDialog(null, "지역을 선택하지 않아 이전 창으로 이동합니다.");
				// 다음페이지 넘어가기
			}
		});
		btn_gangwon.setOpaque(false); // 배경을 투명하게 설정
		btn_gangwon.setContentAreaFilled(false); // 버튼 영역 채우지 않음
		btn_gangwon.setBorderPainted(false);
		btn_gangwon.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_gangwon.setBounds(301, 138, 121, 118);
		panel.add(btn_gangwon);

		JLabel lbl_map = new JLabel("New label");
		lbl_map.setIcon(new ImageIcon(Mb03_map.class.getResource("/img/지도.png")));
		lbl_map.setBounds(62, 70, 483, 601);
		panel.add(lbl_map);

		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Mb03_map.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 650, 870);
		contentPane.add(lbl_bgi);
	}
}
