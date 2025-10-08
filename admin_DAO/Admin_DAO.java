package admin_DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import admin_DBConn.Admin_DBConn;
import admin_VO.Admin_VO;
import user_memberVO.MemberVO;
import user_reservationVO.ReservationVO;

public class Admin_DAO {

	private Connection con;
	PreparedStatement pstmt = null;
	ResultSet rs = null;
	ArrayList<Admin_VO> userList = new ArrayList<>();
	ArrayList<Admin_VO> userList1 = new ArrayList<>();

	public Admin_DAO() {
	    try {
	        new Admin_DBConn(); // 연결 세팅
	        con = Admin_DBConn.getConnection(); // 실제 커넥션 객체 가져오기
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	//회원 조회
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
	
	
	
	 // 회원 삭제 
    public boolean delMem(String id) {
    	String sql = "delete from member where member_id = ?";
    	try {
    		pstmt = con.prepareStatement(sql);
        	pstmt.setString(1, id);
        	pstmt.executeUpdate();
    	} catch (SQLException e) {
            System.out.println("삭제 오류: " + e.getMessage());
            return false;
        }
        return true;
    }


    
	// 예약 삭제
	public int delRes(int reservation_id) {
		int result = 0;
		String sql = "DELETE FROM reservation WHERE reservation_id = ?";

		try {
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, reservation_id);
			result = pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstmt != null) pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}

	// SELECT - 전체 목록
		public ArrayList<ReservationVO> getRes() {
			ArrayList<ReservationVO> list = new ArrayList<>();
			String sql = "SELECT * FROM reservation ORDER BY reservation_id";

			try {
				pstmt = con.prepareStatement(sql);
				rs = pstmt.executeQuery();

				while (rs.next()) {
					ReservationVO vo = new ReservationVO();
					vo.setReservation_id(rs.getInt("reservation_id"));
					vo.setMember_id(rs.getString("member_id"));
					vo.setDays(rs.getInt("days"));
					vo.setTotal_price(rs.getInt("total_price"));
					list.add(vo);
				}
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					if (rs != null) rs.close();
					if (pstmt != null) pstmt.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return list;
		}
	
		

	
}
