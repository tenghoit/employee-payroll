
public class Salary implements PayStructure {

	@Override
	public double getPay(int weeklyHoursWorked, double hourlyRate) {
		// TODO Auto-generated method stub
		return 40 * hourlyRate;
	}

}
