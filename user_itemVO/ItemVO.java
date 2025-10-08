package user_itemVO;

public class ItemVO {
	private int item_id;
	private String item_name;
	private int price;
	private int region_id;
	private String category;
	
	
	
	public ItemVO(String item_name, int price) {
		super();
		this.item_name = item_name;
		this.price = price;
	}


	//default 생성자
	public ItemVO() {}
	
	
	public ItemVO(int item_id, String item_name, int price, int region_id, String category) {
		super();
		this.item_id = item_id;
		this.item_name = item_name;
		this.price = price;
		this.region_id = region_id;
		this.category = category;
	}


	public int getItem_id() {
		return item_id;
	}
	public void setItem_id(int item_id) {
		this.item_id = item_id;
	}
	public String getItem_name() {
		return item_name;
	}
	public void setItem_name(String item_name) {
		this.item_name = item_name;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getRegion_id() {
		return region_id;
	}
	public void setRegion_id(int region_id) {
		this.region_id = region_id;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	
	
	
}
