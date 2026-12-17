package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
	
	// Test 1: Verify that a contact can be added
	@Test
	public void testAddContact() {
		
		// Create a new contact service
		ContactService service = new ContactService();
		
		// Create a contact with a valid information and requirements
		Contact contact = new Contact("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// verify that the contact was added to the service successfully
		assertEquals("Mickalia", service.getContact("101").getFirstName());
	}
	
	// Test 2: Verify that an duplicated contact ID's will be rejected
	@Test
	public void testDuplicateContact() {
		
		// Create a new contact service
		ContactService service = new ContactService();
		
		// Create two contacts with the same contact ID
		Contact contact1 = new Contact("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		Contact contact2 = new Contact("101", "Seriyah", "Jardines",
				"1234567891", "290 Excellence St");
		
		// Add the first contact 
		service.addContact(contact1);
		
		// Verify that adding a contact with the same contact ID will be rejected
		assertThrows(IllegalArgumentException.class, () -> { 
			service.addContact(contact2);
		});
	}
	
	// Test 3: verify that a contact can be deleted
	@Test
	public void testDeleteContact() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// Delete the contact from the service using the contact ID
		service.deleteContact("101");
		
		// verify that the contact was deleted from the service
		assertNull(service.getContact("101"));
	}
	
	// Test 4: Verify that deleting an unknown contact ID will fail
	@Test
	public void testDeleteUnknownContact() {
		
		// Create the empty service 
		ContactService service = new ContactService();
		
		// Try to delete a contact that is unknown
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("001");
		});
			
	}
	
	// Test 5: verify that the contact's first name can be updated
	@Test
	public void testUpdateFirstName() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870", 
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// Change the first name of the contact using the contact ID
		service.updateFirstName("101", "Seriyah");
		
		// Verify that the contat's first name was updated successfully
		assertEquals("Seriyah", service.getContact("101").getFirstName());
	}
	
	// Test 6: Verify that the contact's last name can be updated 
	@Test
	public void testUpdateLastName() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870", 
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// Change the first name of the contact using the contact ID
		service.updateLastName("101", "Jardines");
		
		// Verify that the contat's first name was updated successfully
		assertEquals("Jardines", service.getContact("101").getLastName());
	}
	
	// Test 7: Verify that the contact's phone number can be updated
	@Test
	public void testUpdatePhone() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870", 
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// Change the first name of the contact using the contact ID
		service.updatePhone("101", "1234567891");
		
		// Verify that the contat's first name was updated successfully
		assertEquals("1234567891", service.getContact("101").getPhone());
	}
	
	// Test 8: Verify that the contact's address can be updated 
	@Test
	public void testUpdateAddress() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870", 
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// Change the first name of the contact using the contact ID
		service.updateAddress("101", "290 Excellence St");
		
		// Verify that the contat's first name was updated successfully
		assertEquals("290 Excellence St", service.getContact("101").getAddress());
	}
	
	// Test 9: Verify that any invalid updates will be rejected
	@Test
	public void testInvalidPhoneUpdate() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870", 
				"340 Lakeside Ave");
		
		// Add the contact to the service
		service.addContact(contact);
		
		// A contact's phone number cannot be less than 10 digits
		assertThrows(IllegalArgumentException.class, () -> {
			service.updatePhone("101", "12345");
		});
		
		// Verify that the contact's original phone number remains unchanged
		assertEquals("9866709870", service.getContact("101").getPhone());
		
	}
	
	// Test 10: verify that updating an unknown contact ID is rejected
	@Test
	public void testUpdateUnknownContact() {
		
		// Create the service and a new contact
		ContactService service = new ContactService();
		
		// Try to update a contact that is unknown
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateFirstName("001", "Joshua");
		});	
	}

	
	

}
