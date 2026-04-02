import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PropertyStudentTest {

	private String propertyName = "Landmark";
	private String city = "Silver Spring";
	private double rent = 2350.29;
	private String owner = "John";
	
	Property info = new Property(propertyName, city, rent, owner);
	
	@Test
	public void testPropertyName() {
		assertEquals(propertyName, info.getPropertyName());
	   }
	
	@Test
	public void testCity() {
		assertEquals(city, info.getCity());
	   }
	
	@Test
	public void testRent() {
		assertEquals(rent, info.getRentAmount(), 0.001);
	}
	
	@Test
	public void testOwner() {
		assertEquals(owner, info.getOwner());
	}
	
	@Test
	public void testSetPropertyName() {
		info.setPropertyName("Takoma Apartments");
		assertEquals("Takoma Apartments", info.getPropertyName());
	}
	
	@Test
	public void testSetCity() {
		info.setCity("Silver Spring");
		assertEquals("Silver Spring", info.getCity());
	}
	
	@Test
	public void testSetRentAmount() {
		info.setRentAmount(4536.67);
		assertEquals(4536.67, info.getRentAmount(), 0.001);
	}
	
	@Test
	public void testSetOwner() {
		info.setOwner("Doe");
		assertEquals("Doe", info.getOwner());
	}
	
	@Test
	public void testConstructor() {
		Property p = new Property("Landmark", "Glenmont", 2359.16, "John");
		
		assertEquals("Landmark", p.getPropertyName());
		assertEquals("Glenmont", p.getCity());
		assertEquals(2359.16, p.getRentAmount());
		assertEquals("John", p.getOwner());
	}
}