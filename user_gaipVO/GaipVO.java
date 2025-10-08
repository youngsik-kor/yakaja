//회원가입 VO
package user_gaipVO;

public class GaipVO {
	private String id;
	private String pw;
	private String reservedID;
	
	public GaipVO(String id, String pw) {
		this.id = id;
		this.pw = pw;

	}
	
	public String getId() { 
		return id; 
		}
    public void setId(String id) { 
    	this.id = id;
        }
    public String getPw() {
    	return pw;
    	}
    public void setPw(String pw) { 
    	this.pw = pw; 
    	}
    public String getReservedID() { 
    	return reservedID;
    	}
    public void setReservedID(String reservedID) { 
    	this.reservedID = reservedID;
    	}

	public String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}



}
