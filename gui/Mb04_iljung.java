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

import javax.swing.AbstractListModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import user_itemDAO.ItemDAO;
import user_reservationDAO.ReservationDAO;
import user_reservation_detailDAO.Reservation_detailDAO;
import user_reservation_detailVO.Reservation_detailVO;

public class Mb04_iljung extends JFrame {

	private JPanel contentPane;
	
	static int ilsoo = 4;// = sche 클래스에 저장된 일수 받아옴
	private JTable table_selected;
	static int res_id;
	static String user_id;
	ItemDAO itemdao;
	ReservationDAO resdao;
	Reservation_detailDAO detail;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				String id6="";
				int location=0;
				String city6="";
				String[] mat=null;
				String[] suk=null;
				String[] myung=null;
				try {
					Mb04_iljung frame = new Mb04_iljung(id6, location, city6,  mat, suk,  myung);
					frame.setVisible(true);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * 
	 */

	
	public Mb04_iljung(int ilsoo9,int resid) {// ilsoo받아오는 생성자
		Mb04_iljung.ilsoo = ilsoo9;
		Mb04_iljung.res_id = resid;
		// 디버그확인용: 
		System.out.println("생성자로 넘겨 받은 일수:"+ilsoo);
		System.out.println("생성자로 넘겨받은 resid: "+res_id);
	}

	public int getIlsoo() {// 일수 처리하는 메소드
		return this.ilsoo;
	}
	public int getResId() {// resid
		return this.res_id;
	}

	
	public Mb04_iljung(String id6, int location, String city6, String[] mat, String[] suk, String[] myung)
			throws ClassNotFoundException, SQLException {
		Mb04_iljung i_i = new Mb04_iljung(ilsoo, res_id);
		
		String locationS = "";
		String city = city6;
		user_id = id6;
	

		// --------지역 string으로 변환하는 코드----//
		switch (location) {
		case 1:
			locationS = "경기도";
			break;
		case 2:
			locationS = "강원도";
			break;
		case 3:
			locationS = "충청도";
			break;
		case 4:
			locationS = "전라도";
			break;
		case 5:
			locationS = "경상도";
			break;
		case 6:
			locationS = "제주도";
			break;
		default:
			System.out.println("오류");

		}

		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 870);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(176, 224, 230));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		// ---------로고-------------//
		JLabel lbl_title = new JLabel("");
		lbl_title.setIcon(new ImageIcon(Mb04_iljung.class.getResource("/img/yakaja_logo_300.png")));
		lbl_title.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_title.setBounds(-26, 0, 231, 118);
		contentPane.add(lbl_title);

		// ------------회원id띄워주는 라벨--------------------//
		JLabel lbl_id = new JLabel("");

		lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_id.setBounds(12, 63, 79, 34);
		contentPane.add(lbl_id);
		lbl_id.setText(user_id);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(20, 120, 600, 700);
		contentPane.add(panel);
		panel.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(33, 116, 506, 250);
		panel.add(scrollPane);

		// -------------로그아웃버튼---------------//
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

		// -----------완료버튼---------------//
		JButton btn_save = new JButton("완료");
		btn_save.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				//dispose();
				setVisible(false);
				new Mb05_pay(user_id,res_id).setVisible(true);
			}
		});
		btn_save.setBackground(new Color(0, 128, 192));
		btn_save.setForeground(new Color(255, 255, 255));
		btn_save.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_save.setBounds(480, 10, 108, 41);
		panel.add(btn_save);

		JLabel lbl_loca_city = new JLabel("지역 출력");
		lbl_loca_city.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		lbl_loca_city.setBounds(12, 10, 213, 64);
		panel.add(lbl_loca_city);
		lbl_loca_city.setText(locationS + " " + city);

		JLabel lbl_day = new JLabel("일차");
		lbl_day.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_day.setBounds(137, 84, 69, 24);
		panel.add(lbl_day);

		JLabel lbl_ilsoo = new JLabel("일수");
		lbl_ilsoo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 25));
		lbl_ilsoo.setBounds(81, 71, 52, 32);
		panel.add(lbl_ilsoo);
		lbl_ilsoo.setText("1");

		JLabel lbl_matjip = new JLabel("맛집");
		lbl_matjip.setIcon(new ImageIcon(Mb04_iljung.class.getResource("/img/맛집.png")));
		lbl_matjip.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_matjip.setBounds(33, 376, 137, 41);
		panel.add(lbl_matjip);

		JLabel lbl_sukso = new JLabel("숙소");
		lbl_sukso.setIcon(new ImageIcon(Mb04_iljung.class.getResource("/img/숙소.png")));
		lbl_sukso.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_sukso.setBounds(220, 376, 137, 41);
		panel.add(lbl_sukso);

		JLabel lbl_myungso = new JLabel("관광명소");
		lbl_myungso.setIcon(new ImageIcon(Mb04_iljung.class.getResource("/img/관람차.png")));
		lbl_myungso.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_myungso.setBounds(402, 376, 133, 41);
		panel.add(lbl_myungso);

		// ---------선택한 여행정보 출력해주는 table-------//
		table_selected = new JTable();
		String [] columnNames = {"이름","가격"};
		DefaultTableModel modelT = new DefaultTableModel(new Object[][] {}, columnNames);
		table_selected.setModel(modelT);
		//table_selected.getColumnModel().getColumn(0).setPreferredWidth(647);
		table_selected.getColumnModel().getColumn(1).setMinWidth(100);
		table_selected.getColumnModel().getColumn(1).setMaxWidth(200);
		table_selected.getColumnModel().getColumn(1).setPreferredWidth(150);
		scrollPane.setViewportView(table_selected);
		table_selected.setFont(new Font("나눔고딕", Font.PLAIN, 17));

		// -----------맛집리스트------------//
		DefaultListModel<String> matModel = new <String>DefaultListModel();
		for (String item : mat) {
			matModel.addElement(item);
		}
		JList list_mat = new JList(matModel);
		list_mat.setBackground(new Color(223, 235, 244));
		list_mat.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index_mat = list_mat.getSelectedIndex();
				String selectedMat = (String) list_mat.getModel().getElementAt(index_mat);
				//////////////////////////////////////////////////////////////////
				
				ItemDAO itemdao1 = new ItemDAO();
				int price = itemdao1.getItemPrice(selectedMat);
				
				// table_selected에 저장
				String[] row = {selectedMat , Integer.toString(price) };
				modelT.addRow(row);
			}
		});

		// 여러개 선택 가능하게 설정
		list_mat.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		list_mat.setBounds(33, 425, 137, 204);
		panel.add(list_mat);
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(33, 425, 170, 204);
		panel.add(scrollPane_1);
		scrollPane_1.setViewportView(list_mat);

		// ----------숙소리스트--------------//
		DefaultListModel<String> sukModel = new <String>DefaultListModel();
		for (String item : suk) {
			sukModel.addElement(item);
		}
		JList list_suk = new JList(sukModel);
		list_suk.setBackground(new Color(223, 235, 244));
		list_suk.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index_suk = list_suk.getSelectedIndex();			
				String selectedSuk = (String) list_suk.getModel().getElementAt(index_suk);
				
				ItemDAO itemdao1 = new ItemDAO();
				int price = itemdao1.getItemPrice(selectedSuk);
				
				// table_selected에 저장
				String[] row = {selectedSuk , Integer.toString(price) };
				modelT.addRow(row);
			}
		});
		list_suk.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		list_suk.setBounds(220, 427, 137, 204);
		panel.add(list_suk);

		JScrollPane scrollPane_2 = new JScrollPane(list_suk);
		scrollPane_2.setBounds(220, 427, 170, 204);
		panel.add(scrollPane_2);
		scrollPane_2.setViewportView(list_suk);

		// ---------------명소 리스트-------------------//
		DefaultListModel<String> myungModel = new DefaultListModel<>();
		for (String item : myung) {
		    myungModel.addElement(item);
		}
		JList<String> list_myung = new JList<>(myungModel);
		list_myung.setBackground(new Color(223, 235, 244));
		list_myung.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        // list_myung에서 선택된 인덱스를 가져옴
		        int index_myung = list_myung.getSelectedIndex(); // list_myung에서 직접 선택된 인덱스를 사용
		        String selectedMyung = myungModel.getElementAt(index_myung); // selectedMyung을 모델에서 가져옴

		        ItemDAO itemdao1 = new ItemDAO();
				int price = itemdao1.getItemPrice(selectedMyung);
				
				// table_selected에 저장
				String[] row = {selectedMyung , Integer.toString(price) };
				modelT.addRow(row);

		    }
		});
		list_myung.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		list_myung.setBounds(402, 427, 170, 204);
		panel.add(list_myung);

		JScrollPane scrollPane_3 = new JScrollPane(list_myung);
		scrollPane_3.setBounds(402, 427, 137, 204);
		panel.add(scrollPane_3);
		scrollPane_3.setViewportView(list_myung);


		// --------------저장버튼: DB 연결의 정점...------//
		JButton btn_jujang = new JButton("저장");
		btn_jujang.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
		        
				TableModel model = table_selected.getModel();// 현재 테이블에 있는 값 꺼내오기		        
		        String[] schedules = new String[model.getRowCount()];
		        for (int i = 0; i < model.getRowCount(); i++) {
		            schedules[i] = model.getValueAt(i, 0).toString();
		        }

		        try {
		            itemdao = new ItemDAO();
		            resdao = new ReservationDAO();
		            detail = new Reservation_detailDAO();
		            
		            //resD_id = detail.getresDId();
		            int resid1 = Mb04_iljung.res_id;
		            
		            int[] item_id = itemdao.getItemID(schedules);
		            
		            String[] category = itemdao.getCategory(schedules);
		            
		            int day = Integer.parseInt(lbl_ilsoo.getText().replaceAll("[^0-9]", ""));
		            
		            

		            boolean resulttf= detail.insResDe(resid1, item_id, day,  category);
		            

		            if (resulttf) {
		                System.out.println("모든 예약 상세 입력 완료!");
		            } else {
		                System.out.println("일부 항목 입력 실패");
		            }

		        } catch (ClassNotFoundException | SQLException e1) {
		            e1.printStackTrace();
		        }
			}
		});

		btn_jujang.setForeground(new Color(255, 255, 255));
		btn_jujang.setBackground(new Color(0, 128, 192));
		btn_jujang.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_jujang.setBounds(150, 641, 97, 35);
		panel.add(btn_jujang);

		// ------------다음일차로 넘기는 버튼---------------//
		JButton btn_next = new JButton("▶");
		btn_next.setForeground(new Color(255, 255, 255));
		btn_next.setBackground(new Color(0, 128, 192));
		btn_next.setFont(new Font("굴림", Font.PLAIN, 13));
		btn_next.setBounds(176, 71, 47, 41);
		btn_next.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				modelT.setRowCount(0);// 이전에 선택한 여행정보 테이블에서 지우는 용도
				
				int i = Integer.parseInt(lbl_ilsoo.getText());
				if (i < i_i.getIlsoo()) {
					lbl_ilsoo.setText(Integer.toString(i + 1));
				}
				int day =Integer.parseInt(lbl_ilsoo.getText());
		
				try {
					itemdao = new ItemDAO();
					resdao = new ReservationDAO();
					detail = new Reservation_detailDAO();
					
					int [] itemid = detail.getResDe(res_id, day);
					String [] item_name = itemdao.getItemName(itemid);
					if(item_name!=null) {
					for (int j = 0; j < item_name.length; j++) {
						String [] name = {item_name[j]};
						modelT.addRow(name);
					}
					}
						
				} catch (ClassNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				//table에 넣기
				
				
			}
		});
		panel.add(btn_next);

		// ------------이전일차로 넘기는 버튼-------------------//
		JButton btn_pre = new JButton("◀");
		btn_pre.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				modelT.setRowCount(0);// 이전에 선택한 여행정보 테이블에서 지우는 용도
				
				int i = Integer.parseInt(lbl_ilsoo.getText());
				if (i != 0 && i != 1) {
					lbl_ilsoo.setText(Integer.toString(i - 1));
				}
				int day =Integer.parseInt(lbl_ilsoo.getText());
				
				try {
					itemdao = new ItemDAO();
					resdao = new ReservationDAO();
					detail = new Reservation_detailDAO();
					
					int [] itemid = detail.getResDe(res_id, day);		
					String [] item_name =itemdao.getItemName(itemid);
					if(item_name!=null) {
						for (int j = 0; j < item_name.length; j++) {
							String [] name = {item_name[j]};
							modelT.addRow(name);
						}
						}
							
				} catch (ClassNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		btn_pre.setForeground(new Color(255, 255, 255));
		btn_pre.setBackground(new Color(0, 128, 192));
		btn_pre.setFont(new Font("굴림", Font.PLAIN, 13));
		btn_pre.setBounds(22, 67, 47, 41);
		panel.add(btn_pre);

		// -----------선택했던 여행정보 table에서 선택하여 삭제하는 버튼---------//
		JButton btn_cancel = new JButton("취소");
		btn_cancel.setBackground(new Color(0, 128, 192));
		btn_cancel.setForeground(new Color(255, 255, 255));
		btn_cancel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int[] selectedRows = table_selected.getSelectedRows();// 여러 선택된 행들의 인덱스를 배열로 반환
				for (int i = selectedRows.length - 1; i >= 0; i--) {
					modelT.removeRow(selectedRows[i]);
					int detailid = Integer.parseInt(table_selected.getValueAt(selectedRows[i], 0).toString());
					if(detailid!=0) {
						int result = detail.delResDe(detailid);
						System.out.println(result);
					}
				
				}
				
				
				
			}
			// 이전에 저장버튼을 눌렀다면 DB에 해당 modelT 삭제해주어야함
		});
		btn_cancel.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_cancel.setBounds(325, 641, 97, 35);
		panel.add(btn_cancel);

		JLabel lbl_mb = new JLabel("회원님");
		lbl_mb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		lbl_mb.setBounds(120, 80, 66, 23);
		contentPane.add(lbl_mb);

		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_bgi.setIcon(new ImageIcon(Mb04_iljung.class.getResource("/img/구름배경.png")));
		lbl_bgi.setBounds(0, 0, 650, 870);
		contentPane.add(lbl_bgi);

	}
			
}
