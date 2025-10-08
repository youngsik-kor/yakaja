package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import user_reservationDAO.ReservationDAO;
import user_reservation_detailDAO.Reservation_detailDAO;

public class Mb05_pay extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private String id;  // id 값 저장
    private static int res_id;
    private int result = 0;
    public String textToDisplay = "";
    String msg = "";
    String msg2 = "";

    
    
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    String testId = "qwerty";
                    int resid = res_id;
                    Mb05_pay frame = new Mb05_pay(testId,resid);  // testId로 테스트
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
    public Mb05_pay(String userid,int resid) {  // 생성자에서 userid (id 값) 받기
        this.id = userid;  // 로그인에서 받은 id 값 저장
        this.res_id = resid;
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 870);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(224, 255, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lbl_id = new JLabel("");
        lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        lbl_id.setBounds(29, 73, 79, 41);
        contentPane.add(lbl_id);
        lbl_id.setText(id);

        JLabel lbl_logo = new JLabel("");
        lbl_logo.setIcon(new ImageIcon(Mb05_pay.class.getResource("/img/yakaja_logo_300.png")));
        lbl_logo.setBounds(-26, 0, 231, 118);
        contentPane.add(lbl_logo);

        JLabel lbl_mb = new JLabel("회원님");
        lbl_mb.setBounds(120, 80, 66, 23);
        lbl_mb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        contentPane.add(lbl_mb);

        JPanel panel = new JPanel();
        panel.setBounds(20, 120, 600, 700);
        panel.setBackground(new Color(255, 255, 255));
        contentPane.add(panel);
        panel.setLayout(null);
        
        JTextArea textArea_9 = new JTextArea();
        textArea_9.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 15));
        textArea_9.setBackground(new Color(223, 235, 244));

        JScrollPane scrollPane = new JScrollPane(textArea_9);
        scrollPane.setBounds(36, 101, 522, 492);
        panel.add(scrollPane);

        textArea_9.setBounds(36, 100, 522, 493);
        panel.add(textArea_9);
        scrollPane.setViewportView(textArea_9);
        
        loadResDe(id, textArea_9);  // 예약 정보 로드

        JLabel lblNewLabel_1 = new JLabel("예약한 여행일정");
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setBounds(12, 10, 252, 55);
        lblNewLabel_1.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
        panel.add(lblNewLabel_1);

        // 결제하기 버튼
        JButton btn_pay = new JButton("결제하기");
        btn_pay.setForeground(new Color(255, 255, 255));
        btn_pay.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                msg = textToDisplay;
                msg2 = msg + "-----------------------\n";
                result = JOptionPane.showConfirmDialog(null, msg2 + "주문하시겠습니까?", "결제창", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    // 결제 확정 -> 화면 전환
                    setVisible(false);
                    new Mb06_last(id).setVisible(true);
                } else if (result == JOptionPane.NO_OPTION) {
                    // 아니요 클릭 -> 아무것도 안 함
                    JOptionPane.showMessageDialog(null, "결제가 취소되었습니다.");
                }
            }
        });

        btn_pay.setBounds(223, 633, 128, 46);
        panel.add(btn_pay);
        btn_pay.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        btn_pay.setBackground(new Color(0, 128, 192));

        // 처음으로 가기 버튼
        JButton btn_save = new JButton("처음으로");
        btn_save.setForeground(new Color(255, 255, 255));
        btn_save.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                new Mb01_main(id).setVisible(true);  // 처음 화면으로 돌아가기
            }
        });
        btn_save.setBackground(new Color(0, 153, 204));
        btn_save.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        btn_save.setBounds(460, 10, 128, 40);
        panel.add(btn_save);
        

        // 로그아웃 버튼
        JButton btn_logout = new JButton("로그아웃");
        btn_logout.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                dispose();
                setVisible(false);
                new Mb00_login().setVisible(true);  // 로그아웃 후 로그인 화면으로 이동
            }
        });
        btn_logout.setForeground(new Color(255, 255, 255));
        btn_logout.setBounds(483, 29, 128, 46);
        btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        btn_logout.setBackground(new Color(0, 128, 192));
        contentPane.add(btn_logout);

        // 배경 이미지
        JLabel lbl_bgi = new JLabel("");
        lbl_bgi.setIcon(new ImageIcon(Mb05_pay.class.getResource("/img/구름배경.png")));
        lbl_bgi.setBounds(0, 0, 650, 870);
        contentPane.add(lbl_bgi);
    }

    // 예약 정보 불러오기
    public void loadResDe(String memberId, JTextArea textArea) {
        try {
        	ReservationDAO rsdao = new ReservationDAO();
        	//int resId = rsdao.getResID(memberId);
            Reservation_detailDAO rddao = new Reservation_detailDAO();
            ArrayList<String> details = rddao.getResDeByResId(res_id);
            if (details.isEmpty()) {
                textArea.setText("예약 정보가 없습니다.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (String line : details) {
                    sb.append(line).append("\n");
                }
                textArea.setText(sb.toString());
                textToDisplay = sb.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            textArea.setText("데이터 로드 중 오류가 발생했습니다.");
        }
    }
}
