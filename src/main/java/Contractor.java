
public class Contractor implements PayStructure {

	@Override
	public double getPay(int weeklyHoursWorked, double hourlyRate) {
		// TODO Auto-generated method stub
		int overtimeHours = 0;
				
		if (weeklyHoursWorked > 40) {
			overtimeHours = weeklyHoursWorked - 40;
			weeklyHoursWorked -= overtimeHours;
		}
		
		double normalPay = weeklyHoursWorked * hourlyRate;
		double overtimePay = overtimeHours * (hourlyRate * 1.5);
		
		return normalPay + overtimePay;
	}

}
