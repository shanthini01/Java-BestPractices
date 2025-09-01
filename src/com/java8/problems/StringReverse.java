/**
 * 
 */
package com.java8.problems;

import java.util.Scanner;
import java.util.function.Function;

/**
 * 
 */
public class StringReverse {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)){
			System.out.println("Enter string : ");
			String words = sc.next();

			Function<String, StringBuilder> fn= (a) -> {
				StringBuilder s1 = new StringBuilder();
				for (int i = (a.length() - 1); i >= 0; i--) {
					s1.append(a.charAt(i));
				}
				return s1;
			};
			StringBuilder s = fn.apply(words);
			System.out.println("Reversed string : " + s);

		}
	}

}
