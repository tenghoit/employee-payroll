
public class Employee {
	public Employee(String name, double hourlyRate, int weeklyHoursWorked, PayStructure payStructure) {
		super();
		this.name = name;
		this.hourlyRate = hourlyRate;
		this.weeklyHoursWorked = weeklyHoursWorked;
		this.payStructure = payStructure;
	}

	String name;
	double hourlyRate;
	int weeklyHoursWorked;
	PayStructure payStructure;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getHourlyRate() {
		return hourlyRate;
	}
	public void setHourlyRate(double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}
	public int getWeeklyHoursWorked() {
		return weeklyHoursWorked;
	}
	public void setWeeklyHoursWorked(int weeklyHoursWorked) {
		this.weeklyHoursWorked = weeklyHoursWorked;
	}
	public PayStructure getPayStructure() {
		return payStructure;
	}
	public void setPayStructure(PayStructure payStructure) {
		this.payStructure = payStructure;
	}
	
	public double getPay() {
		return this.payStructure.getPay(this.weeklyHoursWorked, this.hourlyRate);
	}
}
