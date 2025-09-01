/**
 * 
 */
package com.java8.demo;

import java.util.Date;

/**
 * 
 */
public class DateApiPractice1 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Date utildate = new Date();
		java.sql.Date sqlDate = new java.sql.Date(23, 6, 12);
		System.out.println("util : " + utildate);
		System.out.println("sql : " + sqlDate);

	}

}
