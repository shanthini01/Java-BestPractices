/**.
 * 
 */
package com.java8.demo;

import java.util.Scanner;

/**
 * 
 */
public class Demo_Calculator1 {
	public static void main(String[] args) {
		// lambda expression
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value for operand 1 : ");
		int x = sc.nextInt();
		System.out.println("Enter value for operand 2 : ");
		int y = sc.nextInt();

		MyCalculatorDemo adder = (a, b) -> a + b;
		adder.start(); // we can directly use the default method implementations in interface directly
		System.out.println("add : " + adder.calc(x, y));

		MyCalculatorDemo multiplier = (a, b) -> a * b;
		multiplier.start();
		int result = multiplier.calc(x, y);
		System.out.println("multiply : " + result);

		MyCalculatorDemo.sblock(); // static method can called by name of interface directly

		/*--------------------------------------------------------------------------------------------------------*/
		// Anonymous inner class or sub class implementation
		MyCalculatorDemo calcSub = new MyCalculatorDemo() {

			@Override
			public int calc(int a, int b) {
				return a - b;
			}

			@Override
			public void start() {
				System.out.println("inner class override default method");
			}
		};
		calcSub.start();
		System.out.println(calcSub.calc(x, y));

		MyCalculatorDemo.exit();// static method can called by name of interface directly

	}

}
