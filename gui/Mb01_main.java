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
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import gui.Mb00_login;
import gui.Mb02_sche;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Mb01_main extends JFrame {

    private JPanel contentPane;
    String id;

    //---------Login 창에서 id 값 가져와서 사용하는 생성자----------
    public Mb01_main(String id) {
        this.id = id; // login 창에서 가져온 id 값 저장

        System.out.println(this.id);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 870);
        setLocationRelativeTo(null);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        //------------로그아웃 버튼--------------//
        JButton btn_logout = new JButton("로그아웃");
        btn_logout.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new Mb00_login().setVisible(true); // 로그인 창으로 이동
            }
        });
        btn_logout.setForeground(new Color(255, 255, 255));
        btn_logout.setBackground(new Color(0, 128, 192));
        btn_logout.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        btn_logout.setBounds(483, 29, 128, 46);
        contentPane.add(btn_logout);

        //-----------회원님 id 출력하는 label--------------//
        JLabel lbl_id = new JLabel(id); // login 창에서 받아온 값으로 사용
        lbl_id.setBounds(32, 88, 90, 25);
        lbl_id.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        lbl_id.setBackground(Color.YELLOW);
        contentPane.add(lbl_id);

        JLabel lbl_memb = new JLabel("회원님");
        lbl_memb.setBounds(204, 90, 91, 20);
        lbl_memb.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 20));
        contentPane.add(lbl_memb);

        JLabel lbl_title = new JLabel("");
        lbl_title.setIcon(new ImageIcon(Mb01_main.class.getResource("/img/yakaja_logo_300.png")));
        lbl_title.setBounds(-26, 10, 231, 118);
        lbl_title.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 40));
        contentPane.add(lbl_title);

        //----------------새 일정 만들기 버튼----------------//
        JButton btn_new = new JButton("새 일정 만들기");
        
        btn_new.setIcon(new ImageIcon(Mb01_main.class.getResource("/img/새일정.png")));
        btn_new.setForeground(new Color(255, 255, 255));
        btn_new.setBackground(new Color(0, 128, 192));
        btn_new.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
        btn_new.setBounds(165, 285, 290, 80);
        contentPane.add(btn_new);
        btn_new.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new Mb02_sche(id).setVisible(true);  // 새 창 띄우기
                dispose(); // 이건 새 창이 정상적으로 뜬 뒤에 호출되게 해도 충분함
            }
        });

        //----------------일정 불러오기 버튼-------------------//
        JButton btn_bring = new JButton("일정 불러오기");
        btn_bring.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
                new Mb02_01_bul(id).setVisible(true); // id 가지고 이동
            }
        });
        btn_bring.setIcon(new ImageIcon(Mb01_main.class.getResource("/img/돋보기.png")));
        btn_bring.setForeground(new Color(255, 255, 255));
        btn_bring.setBackground(new Color(0, 128, 192));
        btn_bring.setFont(new Font("나눔고딕 ExtraBold", Font.PLAIN, 30));
        btn_bring.setBounds(165, 505, 290, 80);
        contentPane.add(btn_bring);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 255, 255));
        panel.setBounds(20, 120, 600, 700);
        contentPane.add(panel);

        JLabel lbl_bgi = new JLabel("");
        lbl_bgi.setIcon(new ImageIcon(Mb01_main.class.getResource("/img/구름배경.png")));
        lbl_bgi.setBounds(0, 0, 670, 870);
        contentPane.add(lbl_bgi);
    }

    
    
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    // 예시로 id 값을 전달합니다. 실제로는 로그인에서 받아온 id 값을 전달해야 합니다.
                    String userId = "sampleId";  // 예시로 userId를 넘겨줍니다.
                    Mb01_main frame = new Mb01_main(userId);  // id 값을 생성자에 전달
                    frame.setVisible(true);
                    frame.setResizable(false);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
