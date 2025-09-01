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
public class EmployeeDAO {
	public static List<Employees> getAllEmployees() {
		List<Employees> allEmp = new ArrayList<>();
		allEmp.add(new Employees("Anto", 101, 260000.0, 26, "development", LocalDate.of(2023, 03, 23), "sr-dev",
				9870012350L, "anto@hot.mail"));
		return allEmp;
	}

}
