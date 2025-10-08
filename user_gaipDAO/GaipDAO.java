//회원가입 다오
package user_gaipDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dbConn.DBConn;
import user_gaipVO.GaipVO;



public class GaipDAO {
	
	private Connection con;
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	
    public GaipDAO() throws ClassNotFoundException, SQLException {
	        con = new DBConn().getConnection();
    }
    //아이디 중복 확인 메서드 
    public boolean isDuplicateID(String id) {
        String sql = "SELECT COUNT(*) FROM member WHERE member_id = ?";
        boolean isDuplicate = false;
        
        try {
        	pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, id);
        	rs = pstmt.executeQuery();
        	
        	if (rs.next()) {
        		isDuplicate = rs.getInt(1) > 0;
        	}
        } catch(SQLException e) {
        	e.printStackTrace();
        }finally {
        	try {
        		if(rs != null) rs.close();
        		if (pstmt != null) pstmt.close();
        	}catch (SQLException e) {
        		e.printStackTrace();
        	}
        }
        
        return isDuplicate;

}
    
    public boolean insertMember(GaipVO user) {
        // 비밀번호와 아이디가 제대로 입력되었는지 로그로 확인
        System.out.println("회원가입 아이디: " + user.getId());
        System.out.println("회원가입 비밀번호: " + user.getPw());

        // 비밀번호가 null이거나 빈 값일 경우 처리
        if (user.getPw() == null || user.getPw().trim().isEmpty()) {
            System.out.println("비밀번호를 입력해야 합니다.");
            return false;  // 비밀번호가 없으면 등록하지 않음
        }
        
        // SQL 쿼리
        String sql = "INSERT INTO member (member_id, pw) VALUES (?, ?)";
        boolean result = false; 
        
        try {
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, user.getId());  // 아이디 설정
            pstmt.setString(2, user.getPw());  // 비밀번호 설정
            
            int rows = pstmt.executeUpdate();  // 쿼리 실행
            result = rows > 0;  // 삽입 성공 여부
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return result;
    }

    
    

}
