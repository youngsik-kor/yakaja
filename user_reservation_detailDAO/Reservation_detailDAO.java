package user_reservation_detailDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dbConn.DBConn;
import user_reservation_detailVO.Reservation_detailVO;

public class Reservation_detailDAO {
	Connection conn;
	PreparedStatement pstmt = null;
	ResultSet rs = null;

	public Reservation_detailDAO() throws ClassNotFoundException, SQLException {
		conn = new DBConn().getConnection();
	}

	// INSERT - 예약 상세 추가
	public int insResDe(Reservation_detailVO vo) {
		int result = 0;
		String sql = "INSERT INTO reservation_detail (reservation_id, item_id, day, category) VALUES (?, ?, ?, ?)";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, vo.getReservation_id());
			pstmt.setInt(2, vo.getItem_id());
			pstmt.setInt(3, vo.getDay());
			pstmt.setString(4, vo.getCategory());
			result = pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}

	// SELECT - 예약 ID로 상세 리스트 조회
	public ArrayList<Reservation_detailVO> getResDe(int reservation_id) {
		ArrayList<Reservation_detailVO> userList = new ArrayList<>();
		String sql = "SELECT * FROM reservation_detail WHERE reservation_id = ? ORDER BY day";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, reservation_id);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				Reservation_detailVO vo = new Reservation_detailVO();
				vo.setDetail_id(rs.getInt("detail_id"));
				vo.setReservation_id(rs.getInt("reservation_id"));
				vo.setItem_id(rs.getInt("item_id"));
				vo.setDay(rs.getInt("day"));
				vo.setCategory(rs.getString("category"));
				userList.add(vo); // while 루프 내에서 객체 추가
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return userList; // userList 반환
	}

	//memid검색해서, 사용자가 선택한 모든 정보 출력
		public  ArrayList<String> getResDeByMemId(String memberId) {
			ArrayList<String> list = new ArrayList<>();
		    String sql = "SELECT r.reservation_id, rd.day, i.item_name, i.price " +
		                 "FROM reservation r " +
		                 "JOIN reservation_detail rd ON r.reservation_id = rd.reservation_id " +
		                 "JOIN item i ON rd.item_id = i.item_id " +
		                 "WHERE r.member_id = ? " +
		                 "ORDER BY rd.day, rd.detail_id";

		    int totalPrice = 0;
		    int reservationId = 0;
		    try {
		        conn = new DBConn().getConnection();
		        pstmt = conn.prepareStatement(sql);
		        pstmt.setString(1, memberId);
		        rs = pstmt.executeQuery();

		        boolean firstRow = true;
		        int currentDay = -1;
		        int daySum = 0;

		        while (rs.next()) {
		            if (firstRow) {
		                reservationId = rs.getInt("reservation_id"); // 처음 예약ID 저장
		                list.add("선택하신 여행 일정입니다!\n");
		                firstRow = false;
		            }

		            int day = rs.getInt("day");
		            String itemName = rs.getString("item_name");
		            int itemPrice = rs.getInt("price");

		            if (day != currentDay) {
		                if (currentDay != -1) {
		                    // 이전 day 끝날 때, 합산가격 표시
		                    list.add("\n   Day " + currentDay + " 총합: " + String.format("%,d", daySum) + "원\n");
		                }
		                currentDay = day;
		                daySum = 0; // day별 합산 초기화
		                list.add("━━━━━━━━ Day " + currentDay + " ━━━━━━━━");
		            }
		            list.add("- " + itemName + " (가격: " + String.format("%,d", itemPrice) + "원)");

		            daySum += itemPrice;
		            totalPrice += itemPrice;
		        }

		        if (currentDay != -1) {
		            // 마지막 day 총합 표시
		            list.add("\n   -> Day " + currentDay + " 총합: " + String.format("%,d", daySum) + "원\n");
		        }

		        if (reservationId != 0) {
		            // total_price DB 업데이트
		            String updateSql = "UPDATE reservation SET total_price = ? WHERE reservation_id = ?";
		            pstmt = conn.prepareStatement(updateSql);
		            pstmt.setInt(1, totalPrice);
		            pstmt.setInt(2, reservationId);
		            pstmt.executeUpdate();

		            // 마지막에 전체 합산 가격 추가로 표시
		            list.add("\n총 결제 금액: " + String.format("%,d", totalPrice) + "원");
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        try {
		            if (rs != null) rs.close();
		            if (pstmt != null) pstmt.close();
		            if (conn != null) conn.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		    return list;
		}
	
	/*
	// UPDATE - detail_id 기준으로 항목 수정
	public int updResDe(reservation_detailVO vo) {
		int result = 0;
		String sql = "UPDATE reservation_detail SET day=? WHERE detail_id=?";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, vo.getDay());
			pstmt.setInt(2, vo.getDetail_id());
			result = pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	*/
	// DELETE - detail_id로 삭제
	public int delResDe(int detail_id) {
		int result = 0;
		String sql = "DELETE FROM reservation_detail WHERE detail_id = ?";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, detail_id);
			result = pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return result;
	}

	
	/*
	// 사용자의 모든 예약정보 삭제
	public int delResDeByMemId(String memberId) {
	    int result = 0;
	    String sql = "DELETE FROM reservation_detail " +
	                 "WHERE reservation_id IN (SELECT reservation_id FROM reservation WHERE member_id = ?)";

	    try {
	        conn = new yakaja_conn().getConnection();
	        pstmt = conn.prepareStatement(sql);
	        pstmt.setString(1, memberId);
	        result = pstmt.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    return result;
	}
	*/
	
	// 특정 회원의 예약 상세 중 특정 일자의 데이터 삭제
	public int delResDeByMemIdAndDay(String memberId, int day) {
	    int result = 0;
	    String sql = "DELETE FROM reservation_detail " +
	                 "WHERE reservation_id IN (SELECT reservation_id FROM reservation WHERE member_id = ?) " +
	                 "AND day = ?";

	    try {
	        pstmt = conn.prepareStatement(sql);
	        pstmt.setString(1, memberId);
	        pstmt.setInt(2, day);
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

	public int[] getResDe(int reservation_id, int day) {
		ArrayList<Integer> selectedList = new ArrayList<>();
		String sql = "SELECT item_id FROM reservation_detail WHERE reservation_id = ? and day = ?";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, reservation_id);
			pstmt.setInt(2, day);
			
			rs = pstmt.executeQuery();

			while (rs.next()) {
				selectedList.add(rs.getInt("item_id"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		int [] selectedlist = new int [selectedList.size()];
		for (int i = 0; i < selectedList.size(); i++) {
			selectedlist[i]=selectedList.get(i);
		}
		return selectedlist;
	}
	
	public boolean insResDe(int reservation_id, int[] item_id,int day, String[] category) {
		//Reservation_detailVO vo = new Reservation_detailVO();
		int result = 0;
		String sql = "INSERT INTO reservation_detail VALUES (detail_seq.NEXTVAL,?,?,?,?)";
		for (int i = 0; i < item_id.length; i++) {
		try {
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, reservation_id);
			pstmt.setInt(2, item_id[i]);
			pstmt.setInt(3, day);
			pstmt.setString(4, category[i]);
			
			result = pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		}
		if(result > 0)
			return true;
		else
			return false;
	}
	
	public int getresDId() {
		ArrayList <Integer> getDid = new <Integer> ArrayList();
		 int last=0;
		String sqlGetDId = "SELECT detail_id from reservation_detail ORDER BY detail_id";
		try {
			pstmt = conn.prepareStatement(sqlGetDId);
			rs = pstmt.executeQuery();
			 while(rs.next()) {
		        	int resdid = rs.getInt("detail_id") ;
		        	getDid.add(resdid);
			 }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(last);
     
        if(getDid.size()==0) {
        	last = 1;
        }
        else {
        	last += 1 ;
        }
        return last;
	}
	

	public boolean insMultipleItems(int reservationId, String[] itemNames, String[] categories, int[] days) {
        Connection con = null;
        PreparedStatement pstmt = null;
        boolean result = false;
        try {
            con = DBConn.getConnection(); // DB 연결
            con.setAutoCommit(false); // 트랜잭션 시작

            // 여러 항목을 한 번에 삽입
            String sql = "INSERT INTO reservation_detail (reservation_id, item_id, day, category) VALUES (?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);

            for (int i = 0; i < itemNames.length; i++) {
                // item_id를 item_name으로 조회하여 가져오기
                String itemSql = "SELECT item_id FROM item WHERE item_name = ?";
                try (PreparedStatement itemPstmt = con.prepareStatement(itemSql)) {
                    itemPstmt.setString(1, itemNames[i]);
                    try (ResultSet rs = itemPstmt.executeQuery()) {
                        if (rs.next()) {
                            int itemId = rs.getInt("item_id");
                            pstmt.setInt(1, reservationId);  // reservation_id 설정
                            pstmt.setInt(2, itemId);         // item_id 설정
                            pstmt.setInt(3, days[i]);        // day 설정
                            pstmt.setString(4, categories[i]); // category 설정
                            pstmt.addBatch();  // 배치 처리
                        }
                    }
                }
            }

            int[] updateCounts = pstmt.executeBatch();  // 배치 실행
            con.commit();  // 트랜잭션 커밋

            // 배치 실행 결과 확인
            for (int count : updateCounts) {
                if (count <= 0) {
                    result = false;  // 한 항목이라도 실패하면 false 반환
                    break;
                }
            }
            result = true;  // 모든 항목 삽입 성공 시 true 반환

        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback();  // 오류 발생 시 롤백
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (con != null) {
                try {
                    con.setAutoCommit(true);  // 자동 커밋 복원
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }
	public ArrayList<String> getResDeByResId(int resId) {
	      
        ArrayList<String> list = new ArrayList<>();
         String sql = "SELECT r.reservation_id, rd.day, i.item_name, i.price " +
                      "FROM reservation r " +
                      "JOIN reservation_detail rd ON r.reservation_id = rd.reservation_id " +
                      "JOIN item i ON rd.item_id = i.item_id " +
                      "WHERE r.reservation_id = ? " +
                      "ORDER BY rd.day, rd.detail_id";

         int totalPrice = 0;
         int reservationId = 0;
         try {
             conn = new DBConn().getConnection();
             pstmt = conn.prepareStatement(sql);
             pstmt.setInt(1, resId);
             rs = pstmt.executeQuery();

             boolean firstRow = true;
             int currentDay = -1;
             int daySum = 0;

             while (rs.next()) {
                 if (firstRow) {
                     reservationId = rs.getInt("reservation_id"); // 처음 예약ID 저장
                     list.add("선택하신 여행 일정입니다!\n");
                     firstRow = false;
                 }

                 int day = rs.getInt("day");
                 String itemName = rs.getString("item_name");
                 int itemPrice = rs.getInt("price");

                 if (day != currentDay) {
                     if (currentDay != -1) {
                         // 이전 day 끝날 때, 합산가격 표시
                         list.add("\n   Day " + currentDay + " 총합: " + String.format("%,d", daySum) + "원\n");
                     }
                     currentDay = day;
                     daySum = 0; // day별 합산 초기화
                     list.add("━━━━━━━━ Day " + currentDay + " ━━━━━━━━");
                 }
                 list.add("- " + itemName + " (가격: " + String.format("%,d", itemPrice) + "원)");

                 daySum += itemPrice;
                 totalPrice += itemPrice;
             }

             if (currentDay != -1) {
                 // 마지막 day 총합 표시
                 list.add("\n   -> Day " + currentDay + " 총합: " + String.format("%,d", daySum) + "원\n");
             }

             if (reservationId != 0) {
                 // total_price DB 업데이트
                 String updateSql = "UPDATE reservation SET total_price = ? WHERE reservation_id = ?";
                 pstmt = conn.prepareStatement(updateSql);
                 pstmt.setInt(1, totalPrice);
                 pstmt.setInt(2, reservationId);
                 pstmt.executeUpdate();

                 // 마지막에 전체 합산 가격 추가로 표시
                 list.add("\n총 결제 금액: " + String.format("%,d", totalPrice) + "원");
             }

         } catch (Exception e) {
             e.printStackTrace();
         } finally {
             try {
                 if (rs != null) rs.close();
                 if (pstmt != null) pstmt.close();
                 if (conn != null) conn.close();
             } catch (Exception e) {
                 e.printStackTrace();
             }
         }
         return list;
     }
  
	}
	
