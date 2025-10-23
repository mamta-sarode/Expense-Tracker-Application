
public class Expense {
	private String description;
	private double amount;
	private String type;
	
	public Expense(String description,double amount,String type) {
		this.description = description;
		this.amount = amount;
		this.type = type;
	
	}
	
	public String getDescription() {return description;  }
	public double getAmount() {return amount; }
	public String getType() {return type; }
	
	
	public String toString() {
		return type.toUpperCase() + " | " + description + "|" + amount;
	}

}
