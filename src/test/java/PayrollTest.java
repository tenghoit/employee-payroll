import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PayrollTest {
	
	Employee alice;
	Employee bob;
	Employee carl;
	
	Payroll payroll;

	@BeforeEach
	void setUp() throws Exception {
		alice = new Employee("Alice", 20.00, 40, new Salary());
		bob = new Employee("Bob", 20.00, 40, new Contractor());
		carl = new Employee("Carl", 20.00, 40, new Contractor());
		
		payroll = new Payroll();
		
		payroll.addEmployee(alice.getName(), alice.getHourlyRate(), alice.getWeeklyHoursWorked(), alice.getPayStructure());
		payroll.addEmployee(bob.getName(), bob.getHourlyRate(), bob.getWeeklyHoursWorked(), bob.getPayStructure());
		
		
	}

	@Test
	void testPayroll() {
		assertEquals(2, payroll.employees.size());
		assertArrayEquals(new double[]{800.00, 800.00}, payroll.getPayroll(), 0.001);
		
		payroll.setWeeklyHoursWorked(1, 50);
		assertArrayEquals(new double[]{800.00, 1100.00}, payroll.getPayroll(), 0.001);
	}

}
