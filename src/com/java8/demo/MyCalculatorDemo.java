/**
 * 
 */
package com.java8.demo;

/**
 * 
 */
@FunctionalInterface
public interface MyCalculatorDemo {
	public int calc(int a, int b);

	// public void calca(int a, int b);
	default void start() {
		System.out.println("Lets start! Doing arithmetic operation on integers");
	}

	public static void sblock() {
		System.out.println("Static Block of MyCalculatorDemo");

	}
	public static void exit() {
		System.out.println("Static Block exit of MyCalculatorDemo");
		System.exit(0);

	}

	@Override
	String toString();

	@Override
	boolean equals(Object obj);

}
