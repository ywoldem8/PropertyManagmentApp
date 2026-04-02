import java.io.*;
/**
 *@author Yisihak B. Woldemariam
 *@version 1.0
 */
public class ManagmentCompany {

	final int SIZE = 5;
	
	private String name;
	private String taxId;
	private Property[] properties = new Property[SIZE];
	private int propertyCount;

	/**
	 * A parameterized constructor that initializes all private instance variables.
	 * @param name
	 * @param taxId
	 * @param properties
	 * @param propertyCount
	 */
	
	
	public ManagmentCompany(String name, String taxId,
						 Property[] properties, int propertyCount) {
		this.name = name;
		this.taxId = taxId;
		this.properties = properties;
		this.propertyCount = propertyCount;
	}
	/**
	 * A deep copy constructor that deep copies all properties of the Property array.
	 * @param deep
	 */
	public ManagmentCompany(ManagmentCompany deep) {
		
		Property[] deepProp = deep.getProp();
		
		for(int i = 0; i < deepProp.length; i++) {
			this.properties[i] = deepProp[i];
		}
	}
	/**
	 * A method that adds or copies a property to the array and returns the index of error code if full. 
	 * @param p
	 * @return
	 */
	public int addProperty(Property p) {
		
		if(propertyCount < SIZE) {
			properties[propertyCount] = p;
			propertyCount++;
			return propertyCount -1;
		} else {
			return -1;
		}
		
	}
	
		
	/**
	 * A totalRent method that calculates the total rent amount for
	 * all properties in the property array.
	 * @return
	 */
	public double totalRent() {
		double sumOfPropRent = 0.0;
		
		for(int index = 0; index < propertyCount; index++) {
			sumOfPropRent += properties[index].getRentAmount();
		}
		
		return sumOfPropRent;
	}
	
	// A accessor method to returns the number of properties.
	public int getPropertyCount() {
		return propertyCount;
	}
	
	// A accessor method that returns the properties in the Property array.
	public Property[] getProp() {
		return this.properties;
	}
	
	Property prop = new Property();
	
	public String toString() {
		
		String result = "";
		System.out.print("Properties-\n\n");
		
		for(int i = 0; i < propertyCount; i++) {
			result +=  properties[i].toString() + prop.getCity() 
						+ ", " + " Tax Id: " + taxId + "\n";
		}
		
		return result;
		
		
	}
}