package model.entities;

public class Leader extends Employee{

	public Leader() {
		super("Leader");
	}

	@Override
	public Double calculateSalary() {
		return 10000.00;
	}

}
