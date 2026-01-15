package sortering.model;

public class Customer {
	private String lastName;
	private String firstName;
	private int age;
	
	public Customer(String firstName, String lastName, int age) {
		this.lastName = lastName;
		this.firstName = firstName;
		this.age = age;
	}
	


	public int getAge() {
		return age;
	}

	public String getLastName() {
		return lastName;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	@Override
    public String toString(){
		return firstName + " " + lastName + " " + age;
	}

	public int compareTo(Customer other) {
		int firstNameCmp = this.firstName.compareToIgnoreCase(other.firstName);
		if (firstNameCmp != 0) {
			return firstNameCmp;
		}

		int lastNameCmp = this.lastName.compareToIgnoreCase(other.lastName);
		if (lastNameCmp != 0) {
			return lastNameCmp;
		}

		return Integer.compare(this.age, other.age);
	}
}
