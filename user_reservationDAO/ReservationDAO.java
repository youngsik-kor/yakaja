package user_reservationDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dbConn.DBConn;
import user_reservationVO.ReservationVO;

public class ReservationDAO {
	Connection conn;
	PreparedStatement pstmt;
	ResultSet rs;

	public ReservationDAO() throws ClassNotFoundException, SQLException {
		conn = new DBConn().getConnection();
	}

	// INSERT
	public int insRes(ReservationVO vo) {
		int result = 0;
		String sql = "INSERT INTO reservation (reservation_id, member_id, days) VALUES (?, ?, ?)";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, vo.getReservation_id());
			pstmt.setString(2, vo.getMember_id());
			pstmt.setInt(3, vo.getDays());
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
			pstmt = conn.prepareStatement(sql);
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

	// UPDATE
	public int updRes(ReservationVO vo) {
		int result = 0;
		String sql = "UPDATE reservation SET days = ? WHERE reservation_id = ?";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, vo.getDays());
			pstmt.setInt(2, vo.getReservation_id());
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

	
	
	public int delRes(int reservationId) {
	    int result = 0;
	    String sql1 = "DELETE FROM reservation_detail WHERE reservation_id = ?";
	    String sql2 = "DELETE FROM reservation WHERE reservation_id = ?";
	    
	    try {
	        conn.setAutoCommit(false); 

	        pstmt = conn.prepareStatement(sql1);
	        pstmt.setInt(1, reservationId);
	        pstmt.executeUpdate();
	        pstmt.close();

	        pstmt = conn.prepareStatement(sql2);
	        pstmt.setInt(1, reservationId);
	        result = pstmt.executeUpdate();

	        conn.commit(); 
	    } catch (Exception e) {
	        try {
	            conn.rollback(); 
	        } catch (SQLException se) {
	            se.printStackTrace();
	        }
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
	
	public int[] getresId() {
		ArrayList <Integer> getid = new <Integer> ArrayList();
		
		 int last=0;
		String sqlGetId = "SELECT reservation_id from reservation ORDER BY reservation_id ASC";
		try {
			pstmt = conn.prepareStatement(sqlGetId);
			rs = pstmt.executeQuery();
			 while(rs.next()) {
		        	int resid = rs.getInt("reservation_id") ;
		        	getid.add(resid);
		        }
		 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int [] get = new int [getid.size()];
        if(getid.size()==0) {
        	last = 1;
        }
        else {
        	last+=1 ;
        }
        for (int i = 0; i < get.length; i++) {
        	 get[i] = getid.get(i);
		}
        return get;
	}
	
	
	
	public int insertReservation(String memberId, int days) {
	    int result = 0;
	    int reservationId = 0;
	    
	    String sqlSeq = "SELECT reservation_seq.NEXTVAL FROM dual";
	    String sqlInsert = "INSERT INTO reservation (reservation_id, member_id, days, total_price) " +
	                       "VALUES (?, ?, ?, 0)";

	    try {
	        // 시퀀스 값 가져오기
	        pstmt = conn.prepareStatement(sqlSeq);
	        rs = pstmt.executeQuery();
	        if (rs.next()) {
	            reservationId = rs.getInt(1);
	        }
	        rs.close();
	        pstmt.close();

	        // reservation insert
	        pstmt = conn.prepareStatement(sqlInsert);
	        pstmt.setInt(1, reservationId);
	        pstmt.setString(2, memberId);
	        pstmt.setInt(3, days);
	        result = pstmt.executeUpdate();
	        conn.commit();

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

	    return reservationId; // 👈 이렇게 반환해주면 detail insert에 사용 가능
	}


	
	
	public int getResID(String memberId) {
	    int res_id = -1;
	    String sql = "SELECT reservation_id FROM reservation WHERE member_id = ?";

	    try {
	        pstmt = conn.prepareStatement(sql);
	        pstmt.setString(1, memberId); // 바인딩 누락된 부분 추가!
	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            res_id = rs.getInt("reservation_id"); // 컬럼명도 수정!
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
	    return res_id;
	}

	
	
}