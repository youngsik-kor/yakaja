package user_memberVO;

public class MemberVO {
	private String id;
	private String pw;
	private String role;
	
	public MemberVO() {}
	
	public MemberVO(String member_id, String passwd, String role) {
		this.id=member_id;
		this.pw=passwd;
		this.role=role;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getpw() {
		return pw;
	}

	public void setpw(String pw) {
		this.pw = pw;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	
}
