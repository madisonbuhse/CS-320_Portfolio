package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/*
 * Unit tests for Contact.java
 * 
 * Each field has two kinds of test:
 * - a null case
 * - a boundary case
 * 
 * Valid input is tested once per field rahter than per rule, because
 * the constructor validates every field on every call
 */

class ContactTest {
	
	/*
	 * A fully valid contact stores and returns every field unchanged
	 */
	@Test
	void contactIsCreatedWithValidFields() {
		Contact c = new Contact("1234567890", "Jane", "Doe", "1234567890", "1 Main St");
		assertEquals("1234567890", c.getContactId());
		assertEquals("Jane", c.getFirstName());
		assertEquals("Doe", c.getLastName());
		assertEquals("1234567890", c.getPhone());
		assertEquals("1 Main St", c.getAddress());
	}
	
	/*
	 * Null ID is rejected
	 */
	@Test
	void contactIdCannotBeNull() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact(null, "Jane", "Doe", "1234567890", "1 Main St"));
	}
	
	/*
	 * 11 characters is over the 10-character limit, so it must fail
	 */
	@Test
	void contactIdCannotExceedTenCharacters() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("12345678901", "Jane", "Doe", "1234567890", "1 Main St"));
	}
	
	/*
	 * Null first name is rejected
	 */
	@Test
	void firstNameCannotBeNull() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", null, "Doe", "1234567890", "1 Main St"));
	}
	
	/*
	 * First name is 11 characters, must fail
	 */
	@Test
	void firstNameCannotExceedTenCharacters() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Christopher", "Doe", "1234567890", "1 Main St"));
	}
	
	/*
	 * Null last name is rejected
	 */
	@Test
	void lastNameCannotBeNull() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", null, "1234567890", "1 Main St"));
	}
	
	/*
	 * Last name is 11 characters, must fail
	 */
	@Test
	void lastNameCannotExceedTenCharacters() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Christopher", "1234567890", "1 Main St"));
	}
	
	/*
	 * Null phone is rejected
	 */
	@Test
	void phoneCannotBeNull() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Doe", null, "1 Main St"));
	}
	
	/*
	 * Phone must be exactly 10 digits
	 * All inputs outside of that are rejected
	 */
	@Test
	void phoneMustBeExactlyTenDigits() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Doe", "123456789", "1 Main St"));
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Doe", "12345678901", "1 Main St"));
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Doe", "12345abcde", "1 Main St"));
	}
	
	/*
	 * Null address is rejected
	 */
	@Test
	void addressCannotBeNull() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Doe", "1234567890", null));
	}
	
	/*
	 * Address is 31 characters while the limit is 30 characters, so it must fail
	 */
	@Test
	void addressCannotExceedThirtyCharacters() {
		assertThrows(IllegalArgumentException.class, 
				() -> new Contact("1", "Jane", "Doe", "1234567890", "1234567890123456789012345678901"));
	}
	
	/*
	 * Setters accept valid values and the new values are readable back
	 */
	@Test
	void settersUpdateFields() {
		Contact c = new Contact("1", "Jane", "Doe", "1234567890", "1 Main St");
		c.setFirstName("John");
		c.setLastName("Smith");
		c.setPhone("0987654321");
		c.setAddress("2 Oak Ave");
		assertEquals("John", c.getFirstName());
		assertEquals("Smith", c.getLastName());
		assertEquals("0987654321", c.getPhone());
		assertEquals("2 Oak Ave", c.getAddress());
	}
	
	/*
	 * Setters apply the same rules as the constructor
	 * One invalid value per field
	 */
	@Test
	void settersRejectInvalidValues() {
		Contact c = new Contact("1", "Jane", "Doe", "1234567890", "1 Main St");
		assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
		assertThrows(IllegalArgumentException.class, () -> c.setLastName("Christopher"));
		assertThrows(IllegalArgumentException.class, () -> c.setPhone("12345"));
		assertThrows(IllegalArgumentException.class, () -> c.setAddress("1234567890123456789012345678901"));
	}
}

