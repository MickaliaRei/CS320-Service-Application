package contactservice;

// Import the JUnit methods for testing
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {
	
    // Test 1: Check that a valid contact can be created
	@Test
	public void testCreateContact(){
		
		// Create a contact with a valid information and requirements
		Contact contact = new Contact("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
			
		// Perform a check to see if the inputed information was saved correctly
		assertEquals("101", contact.getContactId());
		assertEquals("Mickalia", contact.getFirstName());
		assertEquals("Reid", contact.getLastName());
		assertEquals("9866709870", contact.getPhone());
		assertEquals("340 Lakeside Ave", contact.getAddress());
	}
	
	// Test 2: Perform a check to see if a null contact ID would be rejected
	@Test
	public void testNullContactId() {
		
		// An error message should be expected when the contact ID is null
		assertThrows(IllegalArgumentException.class, ()-> {new Contact(null, 
				"Mickalia", "Reid", "9866709870", "340 Lakeside Ave");
		});
		
	}
	
	// Test 3: Perform a check to ensure a contact ID cannot exceed 10 characters
	@Test
	public void testLongContactId() {
		
		// This contact ID has 11 characters
		assertThrows(IllegalArgumentException.class, ()-> { new Contact
			("12345678999", "Mickalia", "Reid", "9866709870", "340 Lakeside Ave");
		});
	}
	
	// Test 4: Perform a check to ensure that the phone number has exactly 10 digits
	@Test
	public void testInvaldPhone() {
		
		// An entered 6 digit phone number should be rejected 
		assertThrows(IllegalArgumentException.class, ()-> { new Contact 
			("101","Mickalia", "Reid", "986670", "340 Lakeside Ave");
		});
	}
	
	// Test 5: Perform a check to see if the first name can be updated
	@Test
	public void testUpdateFirstName() {
		
		// Create a contact
		Contact contact = new Contact("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Update the first name
		contact.setFirstName("Seriyah");
		
		// verify that the first name of the contact was updated successfully
		assertEquals("Seriyah", contact.getFirstName());

	}
	
	// Test 6: Perform a check to see if a null first name will be rejected
	@Test
	public void testNullFirstName() {
		
		// A contact cannot have a null first name
		assertThrows(IllegalArgumentException.class, () -> { new Contact 
			("101", null, "Reid", "9866709870", "340 Lakeside Ave");
		});
	}
	
	// Test 7: Perform a check to see if a null last name will be rejected
	@Test
	public void testNullLastName() {
		
		// A contact cannot have a null last name
		assertThrows(IllegalArgumentException.class, () -> { new Contact
			("101", "Mickalia", null, "9866709870", "340 Lakeside Ave");
		});
	}
	
	// Test 8: Perform a check to ensure that the contact last name cannot exceed 
	// 10 characters
	@Test
	public void testLongLastName() {
		
		// This last name has more than 11 characters
		assertThrows(IllegalArgumentException.class, () -> { new Contact
			("101", "Mickalia", "Reidalongto", "9866709870", "340 Lakeside Ave");
		});
	}
	
	// Test 9: Perform a check to ensure that a null phone number will be rejected
	@Test
	public void testNullPhone() {
		
		// A contact must enter a phone number
		assertThrows(IllegalArgumentException.class, ()-> { new Contact
			("101", "Mickalia", "Reid", null, "340 Lakeside Ave");
		});
	}
	
	// Test 10: Perform a test to ensure that the phone number only contain numbers
	@Test 
	public void testPhoneLetters() {
		
		// a contact phone number must be exactly 10 digits
		assertThrows(IllegalArgumentException.class, () -> { new Contact 
			("101", "Mickalia", "Reid", "98670box70", "340 Lakeside Ave");
		});
	}
	
	// Test 11: Perform a test to ensure a null address will be rejected
	@Test
	public void testNullAddress() {
		
		// A contact must have enter an address
		assertThrows(IllegalArgumentException.class, () -> { new Contact
			("101", "Mickalia", "Reid", "9866709870", null);
		});
	}
	// Test 12: Perform a test to ensure that the address does not exceed 30 
	// characters
	@Test
	public void testLongAddress() {
		
		// This address exceeds 30 characters
		assertThrows(IllegalArgumentException.class, () -> { new Contact
			("101", "Mickalia", "Reid", "9866709870", 
			"340 Lakeside With An Invalid Apartment");
		});
	}
	
	// Test 13: Perform a check to ensure that the contact's last name can be 
	// updated
	@Test 
	public void testUpdateLastName() {
		
		// Create a contact with a valid information and requirements
		Contact contact = new Contact("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Update the contact's last name
		contact.setLastName("Jardines");
		
		// verify that the last name was updated successfully
		assertEquals("Jardines", contact.getLastName());
	}
	
	// Test 14: Perform a check to ensure that the contact's phone number can be 
	// updated
	@Test
	public void testUpdatePhone() {
		
		// Create a contact with a valid information and requirements
		Contact contact = new Contact("101", "Micklia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Updated the contact's phone number
		contact.setPhone("1234567891");
		
		// verify that the phone number was updated successfully
		assertEquals("1234567891", contact.getPhone());
	}
	
	// Test 15: Perform a check to ensure that the contact's address can be updated
	@Test
	public void testUpdateAddress() {
		
		// Create a contact with a valid information and requirements
		Contact contact = new Contact("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Updated the contact's address
		contact.setAddress("290 Excellence St");
		
		// verify that the address was updated successfully
		assertEquals("290 Excellence St", contact.getAddress());
	}
	
	// Test 16: Perform a check to ensure that any invalid updates will be rejected
	@Test 
	public void testInvalidfirstNameUpdate() {
		
		// Create a contact with a valid information and requirements 
		Contact contact = new Contact("101", "Mickalia", "Reid" ,"9866709870",
				"340 Lakeside Ave");
		
		// A first name with more than 10 characters should be rejected
		assertThrows(IllegalArgumentException.class, () -> { 
			contact.setFirstName("Maryabellan");
		});
		
		// Verify that the original first name was not updated
		assertEquals("Mickalia", contact.getFirstName());
	}
	
	// Test 17: Perform a check to ensure that the contact ID cannot be changed
	@Test
	public void testUnchangedContactId() {
		
		// Create a contact with a valid information and requirements
		Contact contact = new Contact ("101", "Mickalia", "Reid", "9866709870",
				"340 Lakeside Ave");
		
		// Update another field of the contact
		contact.setFirstName("Seriyah");
		
		// verify that the contact ID remains unchanged
		assertEquals("101", contact.getContactId());
	}
}
