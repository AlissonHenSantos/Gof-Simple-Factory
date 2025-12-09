package model.entities;

public class Manager extends Employee {

	public Manager() {
		super("Manager");
	}

	public Double calculateSalary() {
		return 20000.00;
	}

}
