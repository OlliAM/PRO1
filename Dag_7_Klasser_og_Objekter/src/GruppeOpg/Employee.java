package GruppeOpg;

/**
 * Klasse der beskriver en ansat
 *
 * @author mad
 *
 */
public class Employee {
	/*
	 * Attributter der beskriver den ansattes tilstand
	 */
	private String firstName;
	private String lastName;
	private boolean trainee;
	private int age;

	/*
	 * Constructor, når den ansatte oprettes, skal den have et navn. Ved
	 * oprettelse er den ansatte en trainee
	 */
	public Employee(String inputFirstName, String inputLastName, int inputAge) {
		firstName = inputFirstName;
		lastName = inputLastName;
		trainee = true;
		age = inputAge;

	}public Employee() {
		firstName = "Ølver";
	}

	/*
	 * Den ansattes navn kan ændres ved kald af setName metoden
	 */
	public void setFirstName(String inputName) {
		firstName = inputName;
	}

	/*
	 * Man kan få oplyst den ansattes navn, ved at kalde metoden getName
	 */
	public String getFirstName() {
		return firstName;
	}

	/*
	 * Den ansatte kan få ændret trainee status ved at kalde metoden setTrainess
	 */
	public void setTrainee(boolean isTrainee) {
		trainee = isTrainee;
	}

	/*
	 * Man kan få oplyst den ansatte er trainess aktivitet, ved at kalde metoden
	 * isTrainee
	 */
	public boolean isTrainee() {
		return trainee;
	}

	public void printEmployee() {
		System.out.println("*******************");
		System.out.println("Fornavn " + firstName);
		System.out.println("Efternavn " + lastName);
		System.out.println("Trainee " + trainee);
		System.out.println("Age " + age);
		System.out.println();
	}


	/*
	 * Returnerer en kort tekst repræsentation af objektet
	 */
//	public String toString(){
//		return name;
//	}

	public int getAge(){
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void birthday() {
		age++;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
}
