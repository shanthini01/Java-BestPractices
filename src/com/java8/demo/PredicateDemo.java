/**
 * 
 */
package com.java8.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

/**
 * 
 */
public class PredicateDemo {

	public static void main(String[] args) {
		Predicate<Integer> checkIsPositive = (num) -> {
			return num > 0;
		};
		Predicate<Integer> checkIsZero = (num) -> {
			return num == 0;
		};
		Predicate<Integer> checkLessThan18 = (num) -> {
			return num < 18;
		};
		Predicate<Integer> checkgreatThan10 = (num) -> {
			return num > 10;
		};
		Predicate<String> lenStr = (str) -> {
			return str.length() ==5;
		};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int num = sc.nextInt();

		if (checkIsPositive.test(num)) {
			System.out.println(num + " is a positive number ");
		} else if (checkgreatThan10.and(checkLessThan18).test(num)) {
			System.out.println(num + " is a positive number and it lies between Ten to Eighteen!!");
		} else if (checkLessThan18.negate().test(num)) {
			System.out.println(num + " is a positive number and greater than Eighteen!!");
		} else if ((checkIsPositive.negate()).or(checkIsZero).test(num)) {
			System.out.println("Zero or less than zero");
		}
		System.out.println("Enter Word : ");
		String word = sc.next();
		System.out.println("word length is 5 or not: " + lenStr.test(word));
		
		// BiPredicate
		
		List<String> colors = Arrays.asList("Green", "Blue", "Black", "Red", "Brown", "Yellow", "Orange");
		Predicate<String> b = (color) -> {
			return color.startsWith("B");
		};
		System.out.println(colors.stream().filter(b).toList());
		sc.close();
	}
}
