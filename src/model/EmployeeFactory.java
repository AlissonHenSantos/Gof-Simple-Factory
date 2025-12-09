package model;

import model.entities.Employee;
import model.entities.Leader;
import model.entities.Manager;
import model.entities.Programmer;

public class EmployeeFactory {

	private EmployeeFactory() {
	}
	
	public static Employee createEmployee(String code) {
		switch (code) {
		case "programmer": 
			return new Programmer();
		case "leader":
			return new Leader();
		case "manager":
			return new Manager();
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + code);
		}
	}
}
