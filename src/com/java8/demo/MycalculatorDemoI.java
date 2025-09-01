/**
 * 
 */
package com.java8.demo;

/**
 * 
 */
public interface MycalculatorDemoI {
	public int calc(int a, int b, int c);
	default void start() {
		System.out.println("Start method from MycalculatorDemoI");
	}
}
