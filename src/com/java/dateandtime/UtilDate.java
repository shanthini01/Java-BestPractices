/**
 * 
 */
package com.java.dateandtime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

/**
 * 
 */
public class UtilDate {
	/*
	 * java.util.Date
	 * 
	 */
	public static void main(String[] args) throws ParseException {
		// not working properly
		long dates = Date.UTC(2025, 8, 21, 12, 10, 0); // output (milliseconds): 61716600600000
		System.out.println(dates);
		Date date2 = new Date(2025, 8, 21); // output : Mon Sep 21 00:00:00 IST 3925
		System.out.println(date2);
		Date date3 = new Date(2025, 8, 21, 13, 10); // output :Mon Sep 21 13:10:00 IST 3925
		System.out.println(date3);
		Date date4 = new Date(2025, 8, 21, 12, 22, 24); // output : Mon Sep 21 12:22:24 IST 3925
		System.out.println(date4);
		java.sql.Date date5 = new java.sql.Date(2025, 8, 21); // output :3925-09-21
		System.out.println(date5);
		// Date date7 = new Date("2020-8-9"); // not working
		// System.out.println(date7);

		Date currentdate = new Date();// output (current date time): Thu Aug 21 12:02:32 IST 2025
		System.out.println(currentdate);
		
		Long sysDate = System.currentTimeMillis();
		System.out.println(System.currentTimeMillis());// output epoch time : 1755758535477
		// use System.currentTimeMillis() as argument of Date(long)
		Date date1 = new Date(1755758400000L); // output (epoch time) : Thu Aug 21 12:10:00 IST 2025
		System.out.println(date1);
		Date dateSys = new Date(sysDate); // output (epoch time) : Thu Aug 21 12:10:30 IST 2025
		System.out.println(dateSys);

		java.sql.Date date6 = new java.sql.Date(1755758400000L); // output :3925-09-21
		System.out.println(date6);
		java.sql.Date datesys1 = new java.sql.Date(sysDate); // output :3925-09-21
		System.out.println(datesys1);
		String value = "2023/9/3";// "aug 3 2025"
		Date date7 = new Date(value); // not working
		System.out.println(date7);
		// common ways to use date with string in util
		SimpleDateFormat format = new SimpleDateFormat("yyyy/mm/dd");// pattern
		Date date8 = format.parse("2020/9/9");// value should match the pattern
		
		// METHODS in Util.date
		// 1. before()
		System.out.println("before : " + date8.before(date1));
		// 2. after() - 
		System.out.println("after : " + date7.after(date1));
		// 3. clone() - copy
		Object cloneDate = date7.clone();
		System.out.println("clone : " + cloneDate);
		// 4. compareTo() return 0 for equal, -1 for before date , 1 for after date
		System.out.println("compareTo : " + date7.compareTo(date1));
		// 5. equals()
		System.out.println("equals : " + date7.equals(date8));
		// 6. getTime() epoch time in milliseconds
		System.out.println("getTime : " + dateSys.getTime());
		// 7. SetTime()
		Date dateset = new Date();
		dateset.setTime(1755790808114L);
		System.out.println("setTime : " + dateset);

		// 8. hashCode()
		System.out.println("hashcode : " + dateset.hashCode());
		// 9. toString()
		System.out.println("toString : " + dateset.toString());
		// toInstant()
		Instant dateInstant = dateset.toInstant();
		System.out.println("toInstant : " + dateInstant);
		// from(Instant)
		System.out.println("from instant : " + Date.from(dateInstant));


	}

}
