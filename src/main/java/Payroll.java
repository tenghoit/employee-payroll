import java.util.ArrayList;

public class Payroll {

	ArrayList<Employee> employees;
	
	public void addEmployee(String name, double hourlyRate, int weeklyHoursWorked, PayStructure payStructure) {
		this.employees.add(new Employee(name, hourlyRate, weeklyHoursWorked, payStructure));
	}
	
	public double[] getPayroll() {
		double[] payroll = new double[this.employees.size()];
		for(int i = 0; i < this.employees.size(); i++) {
			payroll[i] = this.employees.get(i).getPay();
		}
		return payroll;
	}
	
	public void setWeeklyHoursWorked(int index, int hours) {
		this.employees.get(index).setWeeklyHoursWorked(hours);;
	}

	public Payroll() {
		super();
		employees = new ArrayList<Employee>();
	}
}
