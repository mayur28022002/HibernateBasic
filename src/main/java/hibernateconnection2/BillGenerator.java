package hibernateconnection2;

public class BillGenerator {
	private String name;
	private double price;
	private int qunatity;
	
	public BillGenerator(String name,double price,int qunatity) {
		super();
		this.name=name;
		this.price=price;
		this.qunatity=qunatity;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQunatity() {
		return qunatity;
	}
	public void setQunatity(int qunatity) {
		this.qunatity = qunatity;
	}
	
}
