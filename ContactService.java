package contactservice;

// Import the HashMap data structure to store the contacts in memory
import java.util.HashMap;

public class ContactService {
	
	// Create a HashMap to store the contacts by their unique ID
	private HashMap<String, Contact> contacts = new HashMap<>();
	
	// Add a new contact
	public void addContact(Contact contact) {
		
		// Perform a check to see if the contact is null
		if (contact == null) {
			throw new IllegalArgumentException("The Contact cannot be null");
		}
		
		// Perform a check to see if the contact already exists
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("This Contact ID already exists");
		}
		
		// Add the new contact to the Hash Map
		contacts.put(contact.getContactId(), contact);
	}
	
	// Delete a contact using the contact ID
	public void deleteContact(String contactId) {
		
		// Perform a check on whether the contact exists
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("This contact was not found");
		}
		
		// Remove a contact from the Hash Map
		contacts.remove(contactId);
			
	}
	
	// Retrieve a contact using the contact ID
	public Contact getContact(String contactId) {
		
		// Return the matching contact if it is found or return null if not found
		return contacts.get(contactId);
	}
	
	// Update a contacts's first name
	public void updateFirstName(String contactId, String firstName) {
		
		// Find the contact using the contact ID
		Contact contact = findContact(contactId);
		
		// Update the first name of the contact
		contact.setFirstName(firstName);
	}
	
	// Update a contact's last name
	public void updateLastName(String contactId, String lastName) {
		
		// Find the contact using the contact ID;
		Contact contact = findContact(contactId);
		
		// Update the last name of the contact
		contact.setLastName(lastName);
		
	}
	
	// Update a contact's phone number
	public void updatePhone(String contactId, String phone) {
		
		// Find the contact using the contact ID
		Contact contact = findContact(contactId);
		
		// Update the phone number of the contact
		contact.setPhone(phone);
	}
	
	// Update the contact's address
	public void updateAddress(String contactId, String address) {
		
		// Find the contact using the contact ID
		Contact contact = findContact(contactId);
		
		// Update the address of the contact
		contact.setAddress(address);
	}
	
	// Method used to find a contact by the contact ID
	private Contact findContact(String contactId) {
		
		// Perform a search for the contact in the Hash Map
		Contact contact = contacts.get(contactId);
		
		// Throw an exception if contact does not exist 
		if (contact== null) {
			throw new IllegalArgumentException("The Contact was not found");
		}
		
		// return the contact if the contact exists
		return contact;
	}
	

}
