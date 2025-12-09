package view;

import model.EmployeeFactory;
import model.entities.Employee;

public class Main {

	public static void main(String[] args) {
		Employee  e1 = EmployeeFactory.createEmployee("programmer");
		System.out.println(e1.getPosition() +  " salary: " + e1.calculateSalary());
		
		Employee  e2 = EmployeeFactory.createEmployee("manager");
		System.out.println(e2.getPosition() +  " salary: " + e2.calculateSalary());
		
		Employee e3 = EmployeeFactory.createEmployee("leader");
		System.out.println(e3.getPosition() +  " salary: " + e3.calculateSalary());
	}

}
