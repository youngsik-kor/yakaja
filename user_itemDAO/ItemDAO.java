package user_itemDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import admin_DBConn.Admin_DBConn;
import user_itemVO.ItemVO;

public class ItemDAO {

    private Connection con;

    public ItemDAO() {
        con = Admin_DBConn.getConnection(); // static 연결 사용
    }

    // 1. 항목 추가
    public boolean insItem(String item_name, int price, int region_id, String category) {
        String sql = "INSERT INTO item (item_name, price, region_id, category) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, item_name);
            pstmt.setInt(2, price);
            pstmt.setInt(3, region_id);
            pstmt.setString(4, category);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("insItem 오류: " + e.getMessage());
            return false;
        }
    }

    // 2. 특정 카테고리 & 지역의 item 리스트 조회
    public ArrayList<ItemVO> getItem(String category, int region_id) {
        String sql = "SELECT item_name, price FROM item WHERE category = ? AND region_id = ?";
        ArrayList<ItemVO> itemList = new ArrayList<>();

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, category);
            pstmt.setInt(2, region_id);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    itemList.add(new ItemVO(rs.getString("item_name"), rs.getInt("price")));
                }
            }
        } catch (SQLException e) {
            System.out.println("getItem 오류: " + e.getMessage());
        }

        return itemList;
    }

    // 3. item_id로 가격만 수정
    public boolean updItem(int item_id, int price) {
        String sql = "UPDATE item SET price = ? WHERE item_id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, price);
            pstmt.setInt(2, item_id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("updItem 오류: " + e.getMessage());
            return false;
        }
    }

    // 4. item_id로 삭제
    public boolean delItem(int item_id) {
        String sql = "DELETE FROM item WHERE item_id = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, item_id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("delItem 오류: " + e.getMessage());
            return false;
        }
    }

    // 5. 지역 이름으로 region_id 가져오기
    public int getRegionIdByName(String regionName) {
        String sql = "SELECT region_id FROM region WHERE region_name = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, regionName);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt("region_id");
            }
        } catch (SQLException e) {
            System.out.println("getRegionIdByName 오류: " + e.getMessage());
        }
        return -1;
    }

    // 6. 카테고리+지역+이름으로 item 수정 (이름/가격)
    public boolean updateItem(String category, int regionId, String itemName, String newItemName, int newPrice) {
        String sql = "UPDATE item SET item_name = ?, price = ? WHERE category = ? AND region_id = ? AND item_name = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, newItemName);
            pstmt.setInt(2, newPrice);
            pstmt.setString(3, category);
            pstmt.setInt(4, regionId);
            pstmt.setString(5, itemName);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("updateItem 오류: " + e.getMessage());
            return false;
        }
    }

    // 7. 가격 조회
    public int getItemPrice(String category, int regionId, String itemName) {
        String sql = "SELECT price FROM item WHERE category = ? AND region_id = ? AND item_name = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, category);
            pstmt.setInt(2, regionId);
            pstmt.setString(3, itemName);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt("price");
            }
        } catch (SQLException e) {
            System.out.println("getItemPrice 오류: " + e.getMessage());
        }
        return -1;
    }

    // 8. 가격만 수정
    public boolean updateItemPrice(String category, int regionId, String itemName, int newPrice) {
        String sql = "UPDATE item SET price = ? WHERE category = ? AND region_id = ? AND item_name = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, newPrice);
            pstmt.setString(2, category);
            pstmt.setInt(3, regionId);
            pstmt.setString(4, itemName);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("updateItemPrice 오류: " + e.getMessage());
            return false;
        }
    }
    
    
    public int[] getItemID(String[] itemName) {
        int[] item_id = new int[itemName.length];

        for (int i = 0; i < itemName.length; i++) {
            String sql = "SELECT item_id FROM item WHERE item_name = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setString(1, itemName[i]);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        item_id[i] = rs.getInt("item_id");
                    } else {
                        item_id[i] = -1; // 못 찾으면 -1 표시
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return item_id;
    }

    public int getItemID(String itemName) {
        int item_id = 0 ;
            String sql = "SELECT item_id FROM item WHERE item_name = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setString(1, itemName);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        item_id = rs.getInt("item_id");
                    } else {
                        item_id = -1; // 못 찾으면 -1 표시
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return item_id;
        }

    public int getItemPrice(String itemName) {
        int item_price = 0 ;
            String sql = "SELECT price FROM item WHERE item_name = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setString(1, itemName);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        item_price = rs.getInt("price");
                    } else {
                        item_price = -1; // 못 찾으면 -1 표시
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return item_price;
        } 
    
    
    

    public String[] getCategory(String[] itemName) {
        String[] item_cate = new String[itemName.length];

        for (int i = 0; i < itemName.length; i++) {
            String sql = "SELECT category FROM item WHERE item_name = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setString(1, itemName[i]);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        item_cate[i] = rs.getString("category");
                    } else {
                        item_cate[i] = null; // 카테고리 못 찾으면 null 처리
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return item_cate;
    }

    
    

    public String[] getItemName(int[] itemid) {
        String item_name[] ;
        ArrayList<String> rsname = new <String> ArrayList(); 

        for (int i = 0; i < itemid.length; i++) {
            int item_id = itemid[i];
            String sql = "SELECT item_name FROM item WHERE item_id = ?";  // item_name을 가져와야 하므로 수정

            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setInt(1, item_id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        String itemname = rs.getString("item_name");
                        rsname.add(itemname);
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        item_name = new String[rsname.size()];
        for (int i = 0; i < rsname.size(); i++) {
            item_name[i] = rsname.get(i);
        }

        return item_name;
    }
    
    public String[] getItem_str(String category, int region_id) {
      ArrayList <String> item = new <String> ArrayList();
       String [] model=null;
       String sql = "SELECT item_name, price FROM item WHERE category = ? AND region_id = ?";

       PreparedStatement pstmt = null;
        ResultSet rs = null;
       
       try {
           pstmt = con.prepareStatement(sql);
           pstmt.setString(1, category);
           pstmt.setInt(2, region_id);
           rs = pstmt.executeQuery();

           
           while (rs.next()) {
              
               String item_name = rs.getString("item_name"); 
               String price = Integer.toString(rs.getInt("price"));
               item.add(item_name); 
                     //+ "(가격: "+price+"원)");
               
               }
           model = new String [item.size()];
           
          for(int i = 0 ;i<item.size();i++) {
          model[i] = item.get(i);
          System.out.println(model[i]);
          }
           

       } catch (SQLException e) {
           e.printStackTrace();
       }
       return model;
   
   }
    
    public String[] getItemWithPrice(String category, int region_id) {
        ArrayList<String> itemList = new ArrayList<>();
        String[] result = null;
        String sql = "SELECT item_name, price FROM item WHERE category = ? AND region_id = ?";

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, category);
            pstmt.setInt(2, region_id);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String itemName = rs.getString("item_name");
                    String price = Integer.toString(rs.getInt("price"));
                    // "item_name (가격: price 원)" 형식으로 추가
                    itemList.add(itemName + " (가격: " + price + "원)");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        result = new String[itemList.size()];
        for (int i = 0; i < itemList.size(); i++) {
            result[i] = itemList.get(i);
        }

        return result;
    }

    
}
