/*
 *  Author: Madison Buhse
 *  Date Created: 11/14/2026
 *  Project: Module Three Assignment
 *  Last Update: 11/17/2026
 */

package contactservice;

/*
 * Represents a single contact
 * 
 * Each field is validated when set:
 * - contact ID is immutable once created
 * - name, phone, and address are able to be updated through their setters
 * 
 * Every setter re-runs the same validation used by the constructor, invalid values 
 * can never be stored on an existing object
 */
public class Contact {
	
	// Immutable - assigned once in the constructor and never changed after
	private final String contactId;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// Field constraints, kept as constants so the validator's and error messages can
	// never drift out of sync
	private static final int MAX_ID = 10;
	private static final int MAX_NAME = 10;
	private static final int MAX_ADDRESS = 30;
	private static final int PHONE_LENGTH = 10;
	
	/*
	 * Creates and validates a new contact and all of its fields
	 * 
	 * @param contactId unique identifies, 1-10 characters
	 * @param firstName first name, 1-10 characters
	 * @param lastName  last name, 1-10 characters
	 * @param phone     exactly 10 digits, no separators
	 * @param address   address, 1-30 characters
	 * @throws IllegalArgumentException if any argument is null, empty, or out of range
	 */
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		this.contactId = validateId(contactId);
		this.firstName = validateName(firstName, "First name");
		this.lastName = validateName(lastName, "Last name");
		this.phone = validatePhone(phone);
		this.address = validateAddress(address);
	}
	
	/*
	 * Validates contact ID
	 * 
	 * @param id the ID to check
	 * @return the trimmed ID
	 * @throws IllegalArgumentException if the ID is null, empty, or longer than 10 characters
	 */
	private static String validateId(String id) {
		// Null is checked separately so messages are clear
		// instead of a NullPointerException from strip()
		if (id == null) {
			throw new IllegalArgumentException("Contact ID must not be null.");
		}
		
		// Trim surrounding whitespace so " 123 " and "123" are treated the same
		String trimmed = id.strip();
		
		if (trimmed.isEmpty() || trimmed.length() > MAX_ID) {
			throw new IllegalArgumentException("Contact ID must be 1-" + MAX_ID + " characters.");
		}
		
		return trimmed;
	}
	
	/*
	 * Validates a name field - first and last name - since they both both follow
	 * the same rules
	 * 
	 * @param name the name to check
	 * @param label which name this is in error messages
	 * @return the trimmed name
	 * @throws IllegalArgumentException if name is null, empty, or longer than 10 characters
	 */
	private static String validateName(String name, String label) {
		if (name == null) {
			throw new IllegalArgumentException(label + " must not be null.");
		}
		
		String trimmed = name.strip();
		
		if (trimmed.isEmpty() || trimmed.length() > MAX_NAME) {
			throw new IllegalArgumentException(label + " must be 1-" + MAX_NAME + " characters.");
		}
		
		return trimmed;
	}
	
	/*
	 * Validates the phone number
	 * 
	 * @param phone the phone number to check
	 * @return the trimmed phone number
	 * @throws IllegalArgumentException if the phone field is null or not exactly 10 digits
	 */
	private static String validatePhone(String phone) {
		if (phone == null) {
			throw new IllegalArgumentException("Phone number must not be null.");
		}
		
		String trimmed = phone.strip();
		
		// \d matches a single digit; length is injected from PHONE_LENGTH
		// so the regex and requirement stay in one place
		// No dashes, spaces, or parentheses are accepted.
		if (!trimmed.matches("\\d{" + PHONE_LENGTH + "}")) {
			throw new IllegalArgumentException("Phone must be exactly " + PHONE_LENGTH + " digits.");
		}
		
		return trimmed;
	}
	
	/*
	 * Validates the address
	 * 
	 * @param address the address to check
	 * @return the trimmed address
	 * @throws IllegalArgumentException if the address is null, empty, or longer than 30 characters
	 */
	private static String validateAddress(String address) {
		if (address == null) {
			throw new IllegalArgumentException("Address must not be null.");
		}
		
		String trimmed = address.strip();
		
		if (trimmed.isEmpty() || trimmed.length() > MAX_ADDRESS) {
			throw new IllegalArgumentException("Address must be 1-" + MAX_ADDRESS + " characters.");
		}
		
		return trimmed;
	}
	
	/*
	 * @return the contact ID
	 */
	public String getContactId() { return contactId; }
	
	/*
	 * @return the first name
	 */
	public String getFirstName() { return firstName; }
	
	/*
	 * Updates the first name after validation
	 * 
	 * @param firstName the new first name
	 * @throws IllegalArgumentException if the name is invalid
	 */
	public void setFirstName(String firstName) {
		this.firstName = validateName(firstName, "First name");
	}
	
	/*
	 * @return the last name
	 */
	public String getLastName() { return lastName; }
	
	/*
	 * Updates the last name after validation
	 * 
	 * @param lastName the new last name
	 * @throws IllegalArgumentException if the name is invalid
	 */
	public void setLastName(String lastName) {
		this.lastName = validateName(lastName, "Last name");
	}
	
	/*
	 * @return the phone number
	 */
	public String getPhone() { return phone; }
	
	/*
	 * Updates the phone number after validation
	 * 
	 * @param phone the new phone number, exactly 10 digits
	 * @throws IllegalArgumentException if the phone is invalid
	 */
	public void setPhone(String phone) {
		this.phone = validatePhone(phone);
	}
	
	/*
	 * @return the address
	 */
	public String getAddress() { return address; }
	
	/*
	 * Updates the address after validating it
	 * 
	 * @param address the new address
	 * @throws IllegalArgumentException if the address is invalid
	 */
	public void setAddress(String address) {
		this.address = validateAddress(address);
	}
}