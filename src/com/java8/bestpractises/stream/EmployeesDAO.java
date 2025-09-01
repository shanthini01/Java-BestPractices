/**
 * 
 */
package com.java8.bestpractises.stream;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 */
public class EmployeesDAO {
	public static List<Employees> getAllEmployees() {
		List<Employees> allEmp = new ArrayList<Employees>();
		allEmp.add(new Employees("Anto", 101, 26000.0, 26, "development", LocalDate.of(2019, 03, 23), "sr-dev",
				9870012350L, "anto@hot.mail"));
		allEmp.add(new Employees("buji", 103, 23000.0, 26, "testing", LocalDate.of(2018, 10, 10), "sr-test",
				9870012350L, "buji@hot.mail"));
		allEmp.add(new Employees("dora", 104, 22000.0, 26, "Analysist", LocalDate.of(2021, 03, 29), "sr-ba",
				9870012350L, "dora@hot.mail"));
		allEmp.add(new Employees("raju", 105, 20000.0, 26, "development", LocalDate.of(2023, 02, 19), "sr-dev",
				9870012350L, "raju@hot.mail"));
		allEmp.add(new Employees("po", 106, 18000.0, 26, "testing", LocalDate.of(2022, 11, 17), "jr-test", 9870012350L,
				"po@hot.mail"));
		allEmp.add(new Employees("zoya", 101, 20000.0, 26, "development", LocalDate.of(2021, 06, 23), "jr-dev",
				9870012350L, "zoya@hot.mail"));
		return allEmp;

	}

}
