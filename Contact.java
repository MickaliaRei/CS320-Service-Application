package contactservice;

public class Contact {
	
	// Variables used to store the contact's information
	private final String contactId;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// Constructor to create a new contact
	public Contact(String contactId, String firstName, String lastName, String phone,
			String address) {
		
		// Perform a check on the contact ID to ensure it is not null or too long
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid contact ID");
		}
		
		// Assign the ID to the contact
		this.contactId = contactId;
		
		// Validate and save the remaining information
		setFirstName(firstName);
		setLastName(lastName);
		setPhone(phone);
		setAddress(address);
		
	}
	
	// Use getter methods to return contact information
	public String getContactId() {
		return contactId;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getPhone() {
		return phone;
	}
	
	public String getAddress() {
		return address;
	}
	
	// Use setter method to update the first name
	public void setFirstName(String firstName) {
		
		// The first name cannot be null nor longer than 10 characters
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid first name");
		}
		
		this.firstName = firstName;
	}
	
	// Use setter method to update the last name
	public void setLastName(String lastName) {
		
		// The last name cannot be null nor longer than 10 characters
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid last name");
		}
		
		this.lastName = lastName;
	}
	
	// Use setter method to update the phone number
	public void setPhone(String phone) {
		
		// The phone number must contact exactly 10 digits
		if (phone == null || !phone.matches("[0-9]{10}")){
			throw new IllegalArgumentException("Invalid phone number");
		}
		
		this.phone = phone;
	}
	
	// Use setter method to update the address
	public void setAddress(String address) {
		
		// The address cannot be null nor longer than 30 characters
		if(address == null || address.length()> 30) {
			throw new IllegalArgumentException("Invalid address");
		}
		this.address = address;
	}

}
