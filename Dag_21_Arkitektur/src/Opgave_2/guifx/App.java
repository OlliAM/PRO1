package Opgave_2.guifx;

import Opgave_2.application.controller.Controller;
import Opgave_2.application.model.Company;
import javafx.application.Application;

public class App {

	public static void main(String[] args) {
		initStorage();
		Application.launch(StartWindow.class);
	}
	/**
	 * Initializes the storage with some objects.
	 */
	public static void initStorage() {
		Company c1 = Controller.createCompany("IBM", 37);
		Company c2 = Controller.createCompany("AMD", 40);
		Controller.createCompany("SLED", 45);
		Controller.createCompany("Vector", 32);

		Controller.createEmployee("Bob Dole", 210, c2, 1999);
		Controller.createEmployee("Alice Schmidt", 250, c1);
		Controller.createEmployee("George Down", 150, c2);

		Controller.createEmployee("Rita Uphill", 300);

		Controller.createCustomer("Valter Hvid", c1);
		Controller.createCustomer("Jesse Pinkmand", c1);
	}


}
