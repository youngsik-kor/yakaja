package user_memberDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import admin_DBConn.Admin_DBConn;
import user_memberVO.MemberVO;

public class MemberDAO {
	private Connection con;
    PreparedStatement pstmt = null;
    ResultSet rs = null;

    public MemberDAO() throws SQLException, ClassNotFoundException {
        con = new Admin_DBConn().getConnection();
    }
    
    public ArrayList<MemberVO> getMem() throws SQLException {
        ArrayList<MemberVO> list = new ArrayList<MemberVO>();
        String sql = "SELECT * FROM member order by member_id";
        pstmt = con.prepareStatement(sql);
        rs = pstmt.executeQuery();
        while (rs.next()) {
            String member_id = rs.getString("member_id");
            String pw = rs.getString("pw");
            String role = rs.getString("role");
            
            MemberVO a1 = new MemberVO(member_id, pw, role);
            list.add(a1);
        }
        System.out.println("조회된 회원 정보 수: " + list.size());
        for (MemberVO a1 : list) {
            System.out.println(a1.getId());
            System.out.println(a1.getpw());
            System.out.println(a1.getRole());
        }
        return list;
    }
    
    
    
    public boolean isDuplicate(String member_id) {
        String sql = "SELECT COUNT(*) AS cnt FROM MEMBER WHERE member_id = ?";
        
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, member_id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int count = rs.getInt("cnt");
                    return count > 0;  // count가 1 이상이면 중복
                }
            }
        } catch (SQLException e) {
            System.out.println("중복 오류: " + e.getMessage());
            return false; // 예외 발생 시 false 반환
        }
        return false;  // 결과가 없으면 false 반환
    }
    
    public boolean insMem(String member_id, String passwd, String role) {
		String sql = "insert into member values (?,?,?)";
    	try {
    		pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, member_id);
        	pstmt.setString(2, passwd);
        	pstmt.setString(3, role);
        	pstmt.executeUpdate();
    	} catch (SQLException e) {
            System.out.println("추가 오류: " + e.getMessage());
            return false;
        }
        return true;
	}
    
    
    public boolean insMem2(String member_id, String passwd) {
    	String sql = "insert into member(member_id, pw) values (?,?)";
    	try {
    		pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, member_id);
        	pstmt.setString(2, passwd);
        	pstmt.executeUpdate();
    	} catch (SQLException e) {
            System.out.println("추가 오류: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    
    public boolean updMem(String member_id, String passwd) {
    	String sql = "update member set pw = ? where member_id = ?";
    	try {
    		pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, passwd);
        	pstmt.setString(2, member_id);
        	pstmt.executeUpdate();
    	} catch (SQLException e) {
            System.out.println("추가 오류: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    
    public boolean updMem2(String member_id, String role) {
    	String sql = "update member set role = ? where member_id = ?";
    	try {
    		pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, role);
        	pstmt.setString(2, member_id);
        	pstmt.executeUpdate();
    	} catch (SQLException e) {
            System.out.println("추가 오류: " + e.getMessage());
            return false;
        }
        return true;
    }
    
    public boolean delMem(String member_id) {
    	String sql = "delete from member where member_id = ?";
    	try {
    		pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, member_id);
        	pstmt.executeUpdate();
    	} catch (SQLException e) {
            System.out.println("삭제 오류: " + e.getMessage());
            return false;
        }
        return true;
    }

    
    public String login(String id, String pw) {
        String sql = "SELECT role FROM MEMBER WHERE member_id = ? AND pw = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.setString(2, pw);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role"); // 로그인 성공 시 role 반환
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // 로그인 실패
    }
    
    
    public String loginCheck(String id, String pw) {
        String sql = "SELECT role FROM member WHERE member_id = ? AND pw = ?";
        try {
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, id);
            pstmt.setString(2, pw);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role"); // 로그인 성공 → 역할 반환
            }
        } catch (SQLException e) {
            System.out.println("로그인 오류: " + e.getMessage());
        }
        return null; // 로그인 실패
    }

    
}
