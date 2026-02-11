import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EmployeeTest {
	
	Employee alice;
	Employee bob;

	@BeforeEach
	void setUp() throws Exception {
		alice = new Employee("Alice", 20.00, 40, new Salary());
		bob = new Employee("Bob", 20.00, 40, new Contractor());
	}

	@Test
	void testSalary() {
		assertEquals(800.00, alice.getPay());
		alice.setWeeklyHoursWorked(0);
		assertEquals(800.00, alice.getPay());
	}
	
	@Test
	void testContractor() {
		assertEquals(800.00, bob.getPay());
		bob.setWeeklyHoursWorked(50);
		assertEquals(1100.00, bob.getPay());
	}
	
	

}
