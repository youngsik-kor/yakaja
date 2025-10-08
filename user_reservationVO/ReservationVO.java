package user_reservationVO;

public class ReservationVO {
	private int reservation_id;
	private String member_id;
	private int days;
	private int total_price;

	// 기본 생성자
	public ReservationVO() {}

	// 전체 필드 생성자
	public ReservationVO(int reservation_id, String member_id, int days, int total_price) {
		this.reservation_id = reservation_id;
		this.member_id = member_id;
		this.days = days;
		this.total_price = total_price;
	}

	// Getter, Setter
	public int getReservation_id() {
		return reservation_id;
	}
	public void setReservation_id(int reservation_id) {
		this.reservation_id = reservation_id;
	}

	public String getMember_id() {
		return member_id;
	}
	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public int getDays() {
		return days;
	}
	public void setDays(int days) {
		this.days = days;
	}

	public int getTotal_price() {
		return total_price;
	}
	public void setTotal_price(int total_price) {
		this.total_price = total_price;
	}
}
