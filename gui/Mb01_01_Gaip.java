package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import user_gaipDAO.GaipDAO;
import user_gaipVO.GaipVO;
import javax.swing.JTextPane;

public class Mb01_01_Gaip extends JFrame {

   private JPanel contentPane;
   private JTextField txt_IDinput;
   private JTextField txt_PWinput;

     private JTextField textField;

   /**
    * Launch the application.
    */
   public static void main(String[] args) {
      EventQueue.invokeLater(new Runnable() {
         public void run() {
            try {
               Mb01_01_Gaip frame = new Mb01_01_Gaip();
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
   public Mb01_01_Gaip() {
      setResizable(false);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setBounds(100, 100, 650, 870);
      contentPane = new JPanel();
      contentPane.setBackground(new Color(175, 238, 238));
      contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
      setLocationRelativeTo(null);

      setContentPane(contentPane);
      contentPane.setLayout(null);
      
      JLabel lbl_logo = new JLabel("");
      lbl_logo.setIcon(new ImageIcon(Mb01_01_Gaip.class.getResource("/img/yakaja_logo_300.png")));
      lbl_logo.setBounds(-26, 0, 231, 118);
      lbl_logo.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
      contentPane.add(lbl_logo);
      
      JLabel lbl_mb = new JLabel("회원가입");
      lbl_mb.setBounds(50, 70, 150, 40);
      lbl_mb.setForeground(Color.BLACK);
      lbl_mb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
      contentPane.add(lbl_mb);
      
      JLabel lbl_id = new JLabel("ID :");
      lbl_id.setBounds(119, 236, 79, 40);
      lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
      contentPane.add(lbl_id);
      
      JLabel lbl_pw = new JLabel("PW :");
      lbl_pw.setBounds(119, 316, 100, 40);
      lbl_pw.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
      contentPane.add(lbl_pw);
      
      txt_IDinput = new JTextField();
      txt_IDinput.setBounds(275, 236, 233, 40);
      txt_IDinput.setFont(new Font("나눔고딕", Font.PLAIN, 30));
      contentPane.add(txt_IDinput);
      txt_IDinput.setColumns(10);
      
      txt_PWinput = new JTextField();
      txt_PWinput.setBounds(275, 316, 233, 40);
      txt_PWinput.setFont(new Font("나눔고딕", Font.PLAIN, 30));
      txt_PWinput.setColumns(10);
      contentPane.add(txt_PWinput);
      
      JButton btn_confirm = new JButton("중복확인");
      btn_confirm.setBackground(new Color(0, 128, 192));
      btn_confirm.setForeground(new Color(255, 255, 255));
      btn_confirm.setBounds(383, 285, 127, 25);
      
      
      btn_confirm.addMouseListener(new MouseAdapter() {
    	    @Override
    	    public void mouseClicked(MouseEvent e) {
    	        String inputId = txt_IDinput.getText().trim();

    	        if (inputId.isEmpty()) {
    	            JOptionPane.showMessageDialog(btn_confirm, "빈값입니다", "입력 오류", JOptionPane.WARNING_MESSAGE);
    	            textField.setText("빈 값");
    	            return; // 더 이상 진행하지 않고 종료
    	        }

    	        try {
    	            GaipDAO dao = new GaipDAO();
    	            boolean isDuplicate = dao.isDuplicateID(inputId);

    	            if (isDuplicate) {
    	                JOptionPane.showMessageDialog(btn_confirm, "이미 사용 중인 아이디 입니다", "중복확인", JOptionPane.ERROR_MESSAGE);
    	                textField.setText("사용 불가능");
    	            } else {
    	                JOptionPane.showMessageDialog(btn_confirm, "사용 가능한 아이디 입니다", "중복확인", JOptionPane.INFORMATION_MESSAGE);
    	                JTextPane textPane = new JTextPane();
    	                textField.setText("사용 가능");
    	            }
    	        } catch (Exception ex) {
    	            ex.printStackTrace();
    	            JOptionPane.showMessageDialog(btn_confirm, "DB 오류가 발생했습니다", "오류", JOptionPane.ERROR_MESSAGE);
    	        }
    	    }
    	});

   
      btn_confirm.setFont(new Font("나눔고딕", Font.PLAIN, 20));
      contentPane.add(btn_confirm);
            
      JPanel panel = new JPanel();
      panel.setBackground(new Color(255, 255, 255));
      panel.setBounds(12, 120, 600, 700);
      contentPane.add(panel);
      panel.setLayout(null);
      
      JButton btn_join = new JButton("가입하기");
      btn_join.setBounds(109, 340, 188, 46);
      panel.add(btn_join);
      btn_join.setForeground(new Color(255, 255, 255));
      btn_join.setBackground(new Color(0, 128, 192));
      btn_join.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            
            String inputId = txt_IDinput.getText().trim();
            String inputPw = txt_PWinput.getText().trim();

            try {
                GaipDAO dao = new GaipDAO();
                boolean isSuccess = dao.insertMember(new GaipVO(inputId, inputPw));

                if (isSuccess) {
                    JOptionPane.showMessageDialog(btn_join, "회원가입이 완료되었습니다", "알림", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new Mb00_login().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(btn_join, "회원가입에 실패했습니다", "오류", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(btn_join, "DB 오류가 발생했습니다", "오류", JOptionPane.ERROR_MESSAGE);
            }

         }
      });
      btn_join.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
      
      JButton btn_back = new JButton("뒤로가기");
      btn_back.addMouseListener(new MouseAdapter() {
      	@Override
      	public void mouseClicked(MouseEvent e) {
      		JOptionPane.showMessageDialog(btn_back, "회원가입이 취소되었습니다", "알림", JOptionPane.PLAIN_MESSAGE);
			setVisible(false);// 현재창 종료
			new Mb00_login().setVisible(true);//회원가입창으로 이동
      	}
      });
      btn_back.setForeground(Color.WHITE);
      btn_back.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
      btn_back.setBackground(new Color(0, 128, 192));
      btn_back.setBounds(309, 340, 187, 46);
      panel.add(btn_back);
      
      textField = new JTextField();
      textField.setFont(new Font("나눔고딕", Font.PLAIN, 12));
      textField.setBounds(263, 167, 104, 21);
      panel.add(textField);
      textField.setColumns(10);
      
      JLabel lbl_bgi = new JLabel("");
      lbl_bgi.setIcon(new ImageIcon(Mb01_01_Gaip.class.getResource("/img/구름배경.png")));
      lbl_bgi.setBounds(0, 0, 670, 870);
      contentPane.add(lbl_bgi);
      
   }
}


