package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/*
 * Unit tests for ContactService.java
 * 
 * A fresh service is created prior to every tests, so tests never share state
 * and can run in any order
 * Each test seeds its own contact rather than relying on a fixture, keeping the
 * setup visible at the point it matters
 */
class ContactServiceTest {
	// Rebuild for each test by setUp(), so no test can see another's contacts
	private ContactService service;
	
	@BeforeEach
	void setUp() {
		service = new ContactService();
	}
	
	/*
	 * Adding a contact makes it retrievable by its ID
	 */
	@Test
	void addContactStoresContact() {
		Contact c = new Contact("1", "Jane", "Doe", "1234567890", "1 Main St");
		service.addContact(c);
		assertEquals(c, service.getContact("1"));
	}
	
	/*
	 * Second contact attempting to use an ID already in use is rejected, not overwritten
	 */
	@Test
	void addContactRejectsDuplicateId() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		assertThrows(IllegalArgumentException.class, 
				() -> service.addContact(new Contact("1", "John", "Smith", "0987654321", "2 Oak Ave")));
	}
	
	/*
	 * Null is rejected before any ID lookup happens
	 */
	@Test
	void addContactRejectsNull() {
		assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
	}
	
	/*
	 * After deletion the contact is gone, verified by a failed lookup
	 */
	@Test
	void deleteContactRemovesContact() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		service.deleteContact("1");
		assertThrows(IllegalArgumentException.class, () -> service.getContact("1"));
	}
	
	/*
	 * Deleting an ID that was never added throws rather than doing nothing
	 */
	@Test
	void deleteContactRejectsUnknownId() {
		assertThrows(IllegalArgumentException.class, () -> service.deleteContact("nope"));
	}
	
	/*
	 * Update reaches the stored contact, not a copu
	 */
	@Test
	void updateFirstName() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		service.updateFirstName("1", "John");
		assertEquals("John", service.getContact("1").getFirstName());
	}
	
	/*
	 * Same path as above but for the last name
	 */
	@Test
	void updateLastName() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		service.updateLastName("1", "Smith");
		assertEquals("Smith", service.getContact("1").getLastName());
	}
	
	/*
	 * Same path as above but for the phone number
	 */
	@Test
	void updatePhone() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		service.updatePhone("1", "0987654321");
		assertEquals("0987654321", service.getContact("1").getPhone());
	}
	
	/*
	 * Same path as above but for the address
	 */
	@Test
	void updateAddress() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		service.updateAddress("1", "2 Oak Ave");
		assertEquals("2 Oak Ave", service.getContact("1").getAddress());
	}
	
	/*
	 * All four update methods fail on a missing ID, since they route through getContact()
	 */
	@Test
	void updatesRejectsUnknownId() {
		assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("nope", "John"));
		assertThrows(IllegalArgumentException.class, () -> service.updateLastName("nope", "Smith"));
		assertThrows(IllegalArgumentException.class, () -> service.updatePhone("nope", "0987654321"));
		assertThrows(IllegalArgumentException.class, () -> service.updateAddress("nope", "2 Oak Ave"));
	}
	
	/*
	 * Bad values are caught by Contact setters that each update method delegates to
	 */
	@Test
	void updatedRejectInvalidValues() {
		service.addContact(new Contact("1", "Jane", "Doe", "1234567890", "1 Main St"));
		assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", null));
		assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", "Christopher"));
		assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "12345"));
		assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", "1234567890123456789012345678901"));
	}
}