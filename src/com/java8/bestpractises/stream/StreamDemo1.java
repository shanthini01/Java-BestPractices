/**
 * 
 */
package com.java8.bestpractises.stream;

import java.util.List;

/**
 * 
 */
public class StreamDemo1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		List<Employees> a = EmployeesDAO.getAllEmployees();
		System.out.println("count : " + a.stream().count());
		System.out.println("map : " + a.stream().map(Employees::getDept));

	}

}
