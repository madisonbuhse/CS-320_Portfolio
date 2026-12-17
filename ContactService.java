package contactservice;

import java.util.HashMap;
import java.util.Map;

/*
 * Stores and manages a collection of objects
 * 
 * Contacts are keyed by their contact ID, IDs are unique within the service
 * Every operation that takes an ID throws when no matching contact exists, rather 
 * than returning null or failing silently
 */
public class ContactService {
	// Keyed by contact ID
	private final Map<String, Contact> contacts = new HashMap<>();
	
	/*
	 * Adds a contact to the service
	 * 
	 * @param contact the contact to add
	 * @throws IllegalArgumentException if the contact is null or its ID is already in use
	 */
	public void addContact(Contact contact) {
		// Guard against null before calling getContactId() to prevent NullPointerException
		if (contact == null) {
			throw new IllegalArgumentException("Contact must not be null.");
		}
		
		// IDs must be unique; reject duplicates instead of silently overwriting the existing contact
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact ID already exists: " + contact.getContactId());
		}
		
		contacts.put(contact.getContactId(), contact);
	}
	
	/*
	 * Removes the contact with the given ID
	 * 
	 * @param contactId the ID of the contact to remove
	 * @throws IllegalArgumentException if no contact has that ID
	 */
	public void deleteContact(String contactId) {
		// Checked first so the caller gets a clear error
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("No contact with ID: " + contactId);
		}
		
		contacts.remove(contactId);
	}
	
	/*
	 * Updates the first name of an existing contact
	 * 
	 * @param contactId the ID of the contact to update
	 * @param firstName the near first name
	 * @throws IllegalArgumentException if the contact doesn't exist or the name is invalid
	 */
	public void updateFirstName(String contactId, String firstName) {
		// getContact() handles "not found" case
		// Contact setter handles validation of the new value
		getContact(contactId).setFirstName(firstName);
	}
	
	/*
	 * Updates the last name of an existing contact
	 * 
	 * @param contactId the ID of the contact to update
	 * @param lastName the near last name
	 * @throws IllegalArgumentException if the contact doesn't exist or the name is invalid
	 */
	public void updateLastName(String contactId, String lastName) {
		getContact(contactId).setLastName(lastName);
	}
	
	/*
	 * Updates the phone number of an existing contact
	 * 
	 * @param contactId the ID of the contact to update
	 * @param phone the new phone number, exactly 10 digits
	 * @throws IllegalArgumentException if the contact doesn't exist or the phone number is invalid
	 */
	public void updatePhone(String contactId, String phone) {
		getContact(contactId).setPhone(phone);
	}
	
	/*
	 * Updates the address of an existing contact
	 * 
	 * @param contactId the ID of the contact to update
	 * @param address the new address
	 * @throws IllegalArgumentException if the contact doesn't exist or the address is invalid
	 */
	public void updateAddress(String contactId, String address) {
		getContact(contactId).setAddress(address);
	}
	
	/*
	 * Looks up a contact by ID
	 * 
	 * @param contactId the ID to search for
	 * @return the matching contact
	 * @throws IllegalArgumentException if no contact has that ID
	 */
	public Contact getContact(String contactId) {
		Contact contact = contacts.get(contactId);
		
		// Map.get() returns null for a missing key, doubling as the "not found" check
		// Avoids a second lookup
		if (contact == null) {
			throw new IllegalArgumentException("No contact with ID: " + contactId);
		}
		
		return contact;
	}
}