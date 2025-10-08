package admin_DBConn;

import java.sql.Connection;
import java.sql.DriverManager;

public class Admin_DBConn {

	private static Connection con;

	static {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection(
				"jdbc:oracle:thin:@localhost:1521:xe", "hr", "hr");
		} catch (Exception e) {
			e.printStackTrace(); // 에러만 출력하고 계속 실행되게 함
		}
	}

	public static Connection getConnection() {
		return con;
	}
}
