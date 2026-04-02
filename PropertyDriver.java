

public class PropertyDriver {

	public static void main(String[] args)  {
		
	
		
		
		Property prop = new Property("Landmark", "Glenmont", 2800.00, "Dagem");
		Property prop1 = new Property("The Knoll", "Fairfax", 1800.00, "Kaleb");
		Property prop2 = new Property("Park Wayne", "Silver Spring", 4800.00, "Isaac");
		Property prop3 = new Property("Knights", "Burtunsville", 6800.00, "Abiel");
		Property prop4 = new Property("Landing", "Takoma Park", 800.00, "Tom");
		
		
		Property[] props = {prop, prop1, prop2, prop3, prop4};
		
		int propertyCount = 5;
		
		ManagmentCompany comp = new ManagmentCompany("name", "154-65-2341", props, propertyCount);
		
		
			System.out.println(comp.toString());	
		
			System.out.println("Total Rent: $" + comp.totalRent());
		
	}

}
