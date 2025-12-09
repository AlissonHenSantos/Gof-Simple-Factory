package model.entities;

public class Programmer extends Employee {

	public Programmer() {
		super("Programmer");
	}
	
	public Double calculateSalary() {
		return 5000.00;
	}

}
