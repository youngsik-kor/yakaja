package admin_ItemInfo;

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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import admin_Main.Admin_main;
import user_itemDAO.ItemDAO;
import user_itemVO.ItemVO;
import javax.swing.ImageIcon;

public class Admin_ItemInfo extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea textArea;
	private String value;
	private ItemDAO dao;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Admin_ItemInfo frame = new Admin_ItemInfo();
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
	public Admin_ItemInfo() {
		
			dao = new ItemDAO();
			// 나머지 코드
		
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
		lbl_logo.setBounds(-26, 0, 231, 118);
		lbl_logo.setIcon(new ImageIcon(Admin_ItemInfo.class.getResource("/img/yakaja_logo_300.png")));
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
		
		JLabel lbl_info = new JLabel("아이템 정보");
		lbl_info.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_info.setBounds(20, 20, 269, 50);
		lbl_info.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
		panel.add(lbl_info);
		
		JButton btn_update = new JButton("수정");
		btn_update.setForeground(new Color(255, 255, 255));
		btn_update.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String category = JOptionPane.showInputDialog("수정할 카테고리 (숙박 / 음식 / 관광)");
		        if (category == null || category.trim().isEmpty()) return;
		        category = category.trim();

		        String regionName = JOptionPane.showInputDialog("수정할 지역명 (예: 경기도)");
		        if (regionName == null || regionName.trim().isEmpty()) return;
		        regionName = regionName.trim();

		        String itemName = JOptionPane.showInputDialog("수정할 아이템명을 입력하세요");
		        if (itemName == null || itemName.trim().isEmpty()) return;
		        itemName = itemName.trim();

		        // region_id 가져오기
		        int regionId = dao.getRegionIdByName(regionName);
		        if (regionId == -1) {
		            JOptionPane.showMessageDialog(null, "해당 지역이 존재하지 않습니다.", "오류", JOptionPane.ERROR_MESSAGE);
		            return;
		        }

		        // 현재 가격 조회
		        int currentPrice = dao.getItemPrice(category, regionId, itemName);
		        if (currentPrice == -1) {
		            JOptionPane.showMessageDialog(null, "해당 아이템이 존재하지 않습니다.", "오류", JOptionPane.ERROR_MESSAGE);
		            return;
		        }

		        // 새 가격 입력
		        String newPriceStr = JOptionPane.showInputDialog("현재 가격: " + currentPrice + "원\n새 가격을 입력하세요:");
		        if (newPriceStr == null || newPriceStr.trim().isEmpty()) return;

		        // 새 아이템명 입력
		        String newItemName = JOptionPane.showInputDialog("현재 아이템명: " + itemName + "\n새 아이템명을 입력하세요:");
		        if (newItemName == null || newItemName.trim().isEmpty()) return;

		        try {
		            int newPrice = Integer.parseInt(newPriceStr.trim());

		            boolean success = dao.updateItem(category, regionId, itemName, newItemName, newPrice);

		            if (success) {
		                JOptionPane.showMessageDialog(null, "아이템 정보가 성공적으로 수정되었습니다.");
		            } else {
		                JOptionPane.showMessageDialog(null, "아이템 수정에 실패했습니다.", "오류", JOptionPane.ERROR_MESSAGE);
		            }
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "숫자로 입력해주세요.", "입력 오류", JOptionPane.WARNING_MESSAGE);
		        }
		    }
		});


		btn_update.setBackground(new Color(0, 128, 192));
		btn_update.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_update.setBounds(1081, 40, 128, 46);
		panel.add(btn_update);
		
		JButton btn_jo = new JButton("보기");
		btn_jo.setForeground(new Color(255, 255, 255));
		btn_jo.setBackground(new Color(0, 128, 192));
		btn_jo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_jo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				value=JOptionPane.showInputDialog("조회할 카테고리는 (숙박 / 맛집 / 관광)");
				if (value == null || value.trim().isEmpty()) {
			        JOptionPane.showMessageDialog(null, "카테고리를 입력해주세요.", "입력 오류", JOptionPane.WARNING_MESSAGE);
			        return; // 중단
			    }
			    value = value.trim(); // 앞뒤 공백 제거
			    switch (value) {
		        case "숙박":
		        case "맛집":
		        case "관광":
		        	// 사용자에게 지역명을 입력받음
		        	String regionName = JOptionPane.showInputDialog("조회할 지역명 (예: 경기도)");
		        	if (regionName == null || regionName.trim().isEmpty()) {
		        	    JOptionPane.showMessageDialog(null, "지역명을 입력해주세요.", "입력 오류", JOptionPane.WARNING_MESSAGE);
		        	    return;
		        	}
		        	regionName = regionName.trim();

		        	// DAO를 통해 region_id 조회
		        	int regionId = dao.getRegionIdByName(regionName);

		        	if (regionId == -1) {
		        	    JOptionPane.showMessageDialog(null, "해당 지역을 찾을 수 없습니다.", "지역 오류", JOptionPane.ERROR_MESSAGE);
		        	    return;
		        	}


		            // DAO를 이용해 데이터 조회
		            ArrayList<ItemVO> itemList = dao.getItem(value, regionId);

		            if (itemList.isEmpty()) {
		                JOptionPane.showMessageDialog(null, value + "에 해당하는 정보가 없습니다.", "조회 결과", JOptionPane.INFORMATION_MESSAGE);
		            } else {
		                StringBuilder result = new StringBuilder("[" + value + "] 항목 목록:\n\n");

		                for (ItemVO item : itemList) {
		                    result.append("이름: ").append(item.getItem_name()).append(" / 가격: ").append(item.getPrice()).append("원\n");
		                }

		                textArea.setText(result.toString());
		            }
		            break;
		            
		        default:
		            JOptionPane.showMessageDialog(null, "알 수 없는 카테고리입니다. (숙박/음식/관광 중 입력)", "입력 오류", JOptionPane.WARNING_MESSAGE);
		            }
			}
		});
		btn_jo.setBounds(918, 40, 128, 46);
		panel.add(btn_jo);
	    
	    JScrollPane scrollPane = new JScrollPane();
	    scrollPane.setBounds(25, 100, 1200, 600);
	    panel.add(scrollPane);
	    textArea = new JTextArea();
	    textArea.setBackground(new Color(223, 235, 244));
	    scrollPane.setViewportView(textArea);
	    textArea.setText("여행정보");
	    textArea.setLineWrap(true);
	    textArea.setFont(new Font("나눔고딕", Font.PLAIN, 20));
	    
		
		JButton btn_pre = new JButton("뒤로가기");
		btn_pre.setForeground(new Color(255, 255, 255));
		btn_pre.setBounds(30, 724, 128, 46);
		panel.add(btn_pre);
		btn_pre.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	//관리자 메인화면으로
		        setVisible(false);
		        Admin_main admin_main = new Admin_main();
				admin_main.setVisible(true);
		    }
		});
		btn_pre.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
		btn_pre.setBackground(new Color(0, 128, 192));
		
		
		JLabel lbl_bgi = new JLabel("");
		lbl_bgi.setIcon(new ImageIcon(Admin_ItemInfo.class.getResource("/img/구름배경B.png")));
		lbl_bgi.setBounds(0, 0, 1300, 1000);
		contentPane.add(lbl_bgi);
	}
}