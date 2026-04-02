
public class Property {

	private String propertyName;
	private String city;
	private double rentAmount;
	private String owner;
	
	
	public Property() {
		propertyName = "";
		city = "";
		rentAmount = 0.0;
		owner = "";
		
	}
	
	public Property(Property copy) {
		this.propertyName = copy.propertyName;
		this.city = copy.city;
		this.rentAmount = copy.rentAmount;
		this.owner = copy.owner;
	}
	
	public Property(String propertyName, String city,
					double rentAmount, String owner) {
		
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
	}
	
	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}
	
	public String getPropertyName() {
		return propertyName;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	
	public String getCity () {
		return city;
	}
	
	public void setRentAmount(double rentAmount) {
		this.rentAmount = rentAmount;
	}
	
	public double getRentAmount() {
		return rentAmount;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}
	
	public String getOwner() {
		return owner;
	}
	@Override
	public String toString() {
		return "Property name: " + propertyName + ", City: " + city + ","
				+ "\nRent amount: $" + getRentAmount()+ "," + "\nOwner: " + owner;
	}

}
